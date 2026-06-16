package org.example.tp_odoru.metier;

import org.example.tp_odoru.dao.BadgeRepository;
import org.example.tp_odoru.dao.UtilisateurRepository;
import org.example.tp_odoru.entities.Badge;
import org.example.tp_odoru.entities.Role;
import org.example.tp_odoru.entities.Utilisateur;
import org.example.tp_odoru.utilities.*;
import org.springframework.stereotype.Service;

@Service
public class BadgeService {

    private final BadgeRepository badgeRepository;
    private final UtilisateurRepository utilisateurRepository;

    public BadgeService(BadgeRepository badgeRepository,
                        UtilisateurRepository utilisateurRepository) {
        this.badgeRepository = badgeRepository;
        this.utilisateurRepository = utilisateurRepository;
    }

    public Badge associerBadge(Integer numActeur, String codeBadge, Integer numEleve) {
        Utilisateur acteur = getUtilisateur(numActeur);
        verifierDroitSecretaireOuPresident(acteur);

        Utilisateur eleve = getUtilisateur(numEleve);

        if (eleve.getRole() != Role.ELEVE) {
            throw new AccesInterditException("Un badge ne peut être associé qu'à un élève");
        }

        if (badgeRepository.findByCodeBadge(codeBadge).isPresent()) {
            throw new BadgeDejaExistantException("Ce badge existe déjà");
        }

        if (badgeRepository.findByUtilisateurNumUtilisateur(numEleve).isPresent()) {
            throw new BadgeDejaAssocieException("Cet élève possède déjà un badge");
        }

        Badge badge = new Badge(codeBadge, eleve);
        return badgeRepository.save(badge);
    }

    public Badge dissocierBadge(int numActeur, String codeBadge) {
        Utilisateur acteur = getUtilisateur(numActeur);
        verifierDroitSecretaireOuPresident(acteur);

        Badge badge = badgeRepository.findByCodeBadge(codeBadge)
                .orElseThrow(() -> new BadgeInexistantException("Badge introuvable"));

        badge.setUtilisateur(null);
        return badgeRepository.save(badge);
    }

    public Badge getBadgeParCode(String codeBadge) {
        return badgeRepository.findByCodeBadge(codeBadge)
                .orElseThrow(() -> new BadgeInexistantException("Badge introuvable"));
    }

    private Utilisateur getUtilisateur(int numUtilisateur) {
        return utilisateurRepository.findById(numUtilisateur)
                .orElseThrow(() -> new UtilisateurInexistantException("Utilisateur introuvable"));
    }

    private void verifierDroitSecretaireOuPresident(Utilisateur utilisateur) {
        if (utilisateur.getRole() != Role.SECRETAIRE && utilisateur.getRole() != Role.PRESIDENT) {
            throw new AccesInterditException("Accès refusé : secrétaire ou président requis");
        }
    }
}