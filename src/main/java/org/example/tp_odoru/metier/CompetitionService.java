package org.example.tp_odoru.metier;

import org.example.tp_odoru.dao.CompetitionRepository;
import org.example.tp_odoru.dao.ResultatCompetitionRepository;
import org.example.tp_odoru.dao.UtilisateurRepository;
import org.example.tp_odoru.entities.Competition;
import org.example.tp_odoru.entities.ResultatCompetition;
import org.example.tp_odoru.entities.Role;
import org.example.tp_odoru.entities.Utilisateur;
import org.example.tp_odoru.utilities.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CompetitionService {

    private final CompetitionRepository competitionRepository;
    private final ResultatCompetitionRepository resultatCompetitionRepository;
    private final UtilisateurRepository utilisateurRepository;

    public CompetitionService(CompetitionRepository competitionRepository,
                              ResultatCompetitionRepository resultatCompetitionRepository,
                              UtilisateurRepository utilisateurRepository) {
        this.competitionRepository = competitionRepository;
        this.resultatCompetitionRepository = resultatCompetitionRepository;
        this.utilisateurRepository = utilisateurRepository;
    }

    public Competition creerCompetition(Integer numActeur,
                                        String titre,
                                        int nvCible,
                                        String lieu,
                                        int dureeMinutes,
                                        LocalDateTime date,
                                        Integer numEnseignant) {

        Utilisateur acteur = getUtilisateur(numActeur);
        verifierDroitEnseignantOuPresident(acteur);

        Utilisateur enseignant = getUtilisateur(numEnseignant);

        if (enseignant.getRole() != Role.ENSEIGNANT && enseignant.getRole() != Role.PRESIDENT) {
            throw new AccesInterditException("Le responsable de la compétition doit être enseignant ou président");
        }

        if (enseignant.getNvExpertise() < nvCible) {
            throw new NiveauInvalideException("L'enseignant n'a pas le niveau requis pour cette compétition");
        }

        Competition competition = new Competition(titre, nvCible, lieu, dureeMinutes, date, enseignant);
        return competitionRepository.save(competition);
    }

    public ResultatCompetition saisirResultat(Integer numActeur,
                                              Long competitionId,
                                              Integer numEleve,
                                              double note) {

        Utilisateur acteur = getUtilisateur(numActeur);
        verifierDroitEnseignantOuPresident(acteur);

        Competition competition = competitionRepository.findById(competitionId)
                .orElseThrow(() -> new CompetitionInexistanteException("Compétition introuvable"));

        Utilisateur eleve = getUtilisateur(numEleve);

        if (eleve.getRole() != Role.ELEVE) {
            throw new AccesInterditException("Le résultat doit être associé à un élève");
        }

        if (eleve.getNvExpertise() != competition.getNvCible()) {
            throw new EleveNonInscritException("L'élève n'est pas inscrit à cette compétition");
        }

        verifierNote(note);

        if (resultatCompetitionRepository
                .findByUtilisateurNumUtilisateurAndCompetitionId(numEleve, competitionId)
                .isPresent()) {
            throw new ResultatDejaExistantException("Un résultat existe déjà pour cet élève et cette compétition");
        }

        ResultatCompetition resultat = new ResultatCompetition(note, eleve, competition);
        return resultatCompetitionRepository.save(resultat);
    }

    public Competition getCompetition(Long competitionId) {
        return competitionRepository.findById(competitionId)
                .orElseThrow(() -> new CompetitionInexistanteException("Compétition introuvable"));
    }

    public Iterable<Competition> getToutesLesCompetitions() {
        return competitionRepository.findAll();
    }

    public List<Competition> getCompetitionsParNiveau(int niveau) {
        return competitionRepository.findByNvCible(niveau);
    }

    public List<Competition> getCompetitionsEncadreesPar(int numUtilisateur) {
        return competitionRepository.findByEnseignantNumUtilisateur(numUtilisateur);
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

    private void verifierNote(double note) {
        if (note < 1.0 || note > 10.0) {
            throw new NoteInvalideException("La note doit être comprise entre 1 et 10");
        }

        double arrondi = Math.round(note * 10.0) / 10.0;
        if (Double.compare(arrondi, note) != 0) {
            throw new NoteInvalideException("La note doit avoir une précision de 0.1");
        }
    }
}