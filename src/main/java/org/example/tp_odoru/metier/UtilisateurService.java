package org.example.tp_odoru.metier;

import org.example.tp_odoru.dao.UtilisateurRepository;
import org.example.tp_odoru.entities.Role;
import org.example.tp_odoru.entities.Utilisateur;
import org.example.tp_odoru.utilities.EmailDejaUtiliseException;
import org.example.tp_odoru.utilities.UtilisateurExistantException;
import org.example.tp_odoru.utilities.UtilisateurInexistantException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;

    public UtilisateurService(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    public Utilisateur creerUtilisateur(Utilisateur utilisateur) {
        if (utilisateurRepository.findByEmail(utilisateur.getEmail()).isPresent()) {
            throw new EmailDejaUtiliseException("Un utilisateur avec cet email existe déjà");
        }

        utilisateur.setNumUtilisateur(null);
        return utilisateurRepository.save(utilisateur);
    }

    public Utilisateur getUtilisateur(int numUtilisateur) {
        return utilisateurRepository.findById(numUtilisateur)
                .orElseThrow(() -> new UtilisateurInexistantException("Utilisateur introuvable"));
    }

    public Iterable<Utilisateur> getTousLesUtilisateurs() {
        return utilisateurRepository.findAll();
    }

    public List<Utilisateur> getUtilisateursParRole(Role role) {
        return utilisateurRepository.findByRole(role);
    }

    public List<Utilisateur> getElevesInscritsAuNiveau(int nvCible) {
        return utilisateurRepository.findByRoleAndNvExpertise(Role.ELEVE, nvCible);
    }
}