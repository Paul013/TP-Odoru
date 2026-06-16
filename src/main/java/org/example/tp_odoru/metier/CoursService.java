package org.example.tp_odoru.metier;

import org.example.tp_odoru.dao.CoursRepository;
import org.example.tp_odoru.dao.PresenceRepository;
import org.example.tp_odoru.dao.UtilisateurRepository;
import org.example.tp_odoru.entities.Cours;
import org.example.tp_odoru.entities.Presence;
import org.example.tp_odoru.entities.Role;
import org.example.tp_odoru.entities.Utilisateur;
import org.example.tp_odoru.utilities.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CoursService {

    private final CoursRepository coursRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final PresenceRepository presenceRepository;

    public CoursService(CoursRepository coursRepository,
                        UtilisateurRepository utilisateurRepository,
                        PresenceRepository presenceRepository) {
        this.coursRepository = coursRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.presenceRepository = presenceRepository;
    }

    public Cours creerCours(int numActeur,
                            String titre,
                            int nvCible,
                            String lieu,
                            int dureeMinutes,
                            LocalDateTime date,
                            int numEnseignant) {

        Utilisateur acteur = getUtilisateur(numActeur);
        verifierDroitEnseignantOuPresident(acteur);

        if (!date.toLocalDate().isAfter(LocalDate.now().plusDays(7))) {
            throw new DateInvalideException("La date du cours doit être supérieure de plus de 7 jours calendaires par rapport à aujourd'hui");
        }

        Utilisateur enseignant = getUtilisateur(numEnseignant);

        if (enseignant.getRole() != Role.ENSEIGNANT && enseignant.getRole() != Role.PRESIDENT) {
            throw new AccesInterditException("Le responsable du cours doit être enseignant ou président");
        }

        if (enseignant.getNvExpertise() < nvCible) {
            throw new NiveauInvalideException("L'enseignant n'a pas le niveau requis pour ce cours");
        }

        Cours cours = new Cours(titre, nvCible, lieu, dureeMinutes, date, enseignant);
        return coursRepository.save(cours);
    }

    public Cours getCours(Long coursId) {
        return coursRepository.findById(coursId)
                .orElseThrow(() -> new CoursInexistantException("Cours introuvable"));
    }

    public Iterable<Cours> getTousLesCours() {
        return coursRepository.findAll();
    }

    public List<Cours> getCoursParNiveau(int niveau) {
        return coursRepository.findByNvCible(niveau);
    }

    public List<Cours> getCoursEnseignesPar(Integer numUtilisateur) {
        return coursRepository.findByEnseignantNumUtilisateur(numUtilisateur);
    }

    public List<Utilisateur> getElevesInscrits(Long coursId) {
        Cours cours = getCours(coursId);
        return utilisateurRepository.findByRoleAndNvExpertise(Role.ELEVE, cours.getNvCible());
    }

    public List<Presence> getPresencesDuCours(Long coursId) {
        return presenceRepository.findAllByCoursId(coursId);
    }

    public List<Presence> getCoursSuivisParEleve(Integer numUtilisateur) {
        return presenceRepository.findAllByEleveNumUtilisateur(numUtilisateur);
    }

    private Utilisateur getUtilisateur(int numUtilisateur) {
        return utilisateurRepository.findById(numUtilisateur)
                .orElseThrow(() -> new UtilisateurInexistantException("Utilisateur introuvable"));
    }

    private void verifierDroitEnseignantOuPresident(Utilisateur utilisateur) {
        if (utilisateur.getRole() != Role.ENSEIGNANT && utilisateur.getRole() != Role.PRESIDENT) {
            throw new AccesInterditException("Accès refusé : enseignant ou président requis");
        }
    }
}