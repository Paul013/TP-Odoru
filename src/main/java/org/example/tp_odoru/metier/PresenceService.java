package org.example.tp_odoru.metier;

import org.example.tp_odoru.dao.BadgeRepository;
import org.example.tp_odoru.dao.CoursRepository;
import org.example.tp_odoru.dao.PresenceRepository;
import org.example.tp_odoru.entities.Badge;
import org.example.tp_odoru.entities.Cours;
import org.example.tp_odoru.entities.Presence;
import org.example.tp_odoru.entities.Role;
import org.example.tp_odoru.entities.Utilisateur;
import org.example.tp_odoru.utilities.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PresenceService {

    private final PresenceRepository presenceRepository;
    private final BadgeRepository badgeRepository;
    private final CoursRepository coursRepository;

    public PresenceService(PresenceRepository presenceRepository,
                           BadgeRepository badgeRepository,
                           CoursRepository coursRepository) {
        this.presenceRepository = presenceRepository;
        this.badgeRepository = badgeRepository;
        this.coursRepository = coursRepository;
    }

    /**
     * Simulation du boîtier de badgeage
     */
    public Presence enregistrerBadgeage(String codeBadge, Long coursId) {
        Badge badge = badgeRepository.findByCodeBadge(codeBadge)
                .orElseThrow(() -> new BadgeInexistantException("Badge introuvable"));

        Utilisateur eleve = badge.getUtilisateur();
        if (eleve == null) {
            throw new PorteurBadgeInexistantException("Aucun porteur associé à ce badge");
        }

        if (eleve.getRole() != Role.ELEVE) {
            throw new AccesInterditException("Seul un élève peut badger sur un cours");
        }

        Cours cours = coursRepository.findById(coursId)
                .orElseThrow(() -> new CoursInexistantException("Cours introuvable"));

        if (eleve.getNvExpertise() != cours.getNvCible()) {
            throw new EleveNonInscritException("L'élève n'est pas inscrit à ce cours");
        }

        if (presenceRepository.findByEleveNumUtilisateurAndCoursId(eleve.getNumUtilisateur(), coursId).isPresent()) {
            throw new PresenceDejaEnregistreeException("Présence déjà enregistrée pour ce cours");
        }

        Presence presence = new Presence(eleve, cours, LocalDateTime.now());
        return presenceRepository.save(presence);
    }
}