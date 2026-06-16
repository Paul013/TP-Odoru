package org.example.tp_odoru.metier;

import org.example.tp_odoru.dao.CompetitionRepository;
import org.example.tp_odoru.dao.ResultatCompetitionRepository;
import org.example.tp_odoru.dao.UtilisateurRepository;
import org.example.tp_odoru.entities.*;
import org.example.tp_odoru.utilities.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CompetitionServiceTest {

    @Mock
    private CompetitionRepository competitionRepository;

    @Mock
    private ResultatCompetitionRepository resultatCompetitionRepository;

    @Mock
    private UtilisateurRepository utilisateurRepository;

    @InjectMocks
    private CompetitionService competitionService;

    private Adresse adresse;
    private Utilisateur enseignant;
    private Utilisateur eleve;
    private Competition competition;

    @BeforeEach
    void setUp() {
        adresse = new Adresse("12", "Rue de la Paix", "Paris", "France");
        enseignant = new Utilisateur(Role.ENSEIGNANT, 1, "Prof", "Jean", "jean@test.com", "mdp", adresse, 3);
        eleve = new Utilisateur(Role.ELEVE, 2, "Dupont", "Paul", "paul@test.com", "mdp", adresse, 2);
        competition = new Competition("Tournoi", 2, "Dojo", 90, LocalDateTime.now().plusDays(10), enseignant);
    }

    @Test
    void saisirResultat_valide_retourneResultat() {
        ResultatCompetition resultat = new ResultatCompetition(7.5, eleve, competition);
        when(utilisateurRepository.findById(1)).thenReturn(Optional.of(enseignant));
        when(competitionRepository.findById(1L)).thenReturn(Optional.of(competition));
        when(utilisateurRepository.findById(2)).thenReturn(Optional.of(eleve));
        when(resultatCompetitionRepository.findByUtilisateurNumUtilisateurAndCompetitionId(2, 1L))
                .thenReturn(Optional.empty());
        when(resultatCompetitionRepository.save(any())).thenReturn(resultat);

        ResultatCompetition result = competitionService.saisirResultat(1, 1L, 2, 7.5);

        assertNotNull(result);
        verify(resultatCompetitionRepository).save(any());
    }

    @Test
    void saisirResultat_noteHorsPlage_leveNoteInvalide() {
        when(utilisateurRepository.findById(1)).thenReturn(Optional.of(enseignant));
        when(competitionRepository.findById(1L)).thenReturn(Optional.of(competition));
        when(utilisateurRepository.findById(2)).thenReturn(Optional.of(eleve));

        assertThrows(NoteInvalideException.class,
                () -> competitionService.saisirResultat(1, 1L, 2, 11.0));

        verify(resultatCompetitionRepository, never()).save(any());
    }

    @Test
    void saisirResultat_precisionNoteInvalide_leveNoteInvalide() {
        when(utilisateurRepository.findById(1)).thenReturn(Optional.of(enseignant));
        when(competitionRepository.findById(1L)).thenReturn(Optional.of(competition));
        when(utilisateurRepository.findById(2)).thenReturn(Optional.of(eleve));

        assertThrows(NoteInvalideException.class,
                () -> competitionService.saisirResultat(1, 1L, 2, 5.55));

        verify(resultatCompetitionRepository, never()).save(any());
    }

    @Test
    void saisirResultat_resultatDejaExistant_leveException() {
        ResultatCompetition existant = new ResultatCompetition(6.0, eleve, competition);
        when(utilisateurRepository.findById(1)).thenReturn(Optional.of(enseignant));
        when(competitionRepository.findById(1L)).thenReturn(Optional.of(competition));
        when(utilisateurRepository.findById(2)).thenReturn(Optional.of(eleve));
        when(resultatCompetitionRepository.findByUtilisateurNumUtilisateurAndCompetitionId(2, 1L))
                .thenReturn(Optional.of(existant));

        assertThrows(ResultatDejaExistantException.class,
                () -> competitionService.saisirResultat(1, 1L, 2, 8.0));

        verify(resultatCompetitionRepository, never()).save(any());
    }

    @Test
    void saisirResultat_eleveNonInscrit_leveException() {
        Utilisateur eleveAutreNiveau = new Utilisateur(Role.ELEVE, 3, "Martin", "Luc", "luc@test.com", "mdp", adresse, 4);
        when(utilisateurRepository.findById(1)).thenReturn(Optional.of(enseignant));
        when(competitionRepository.findById(1L)).thenReturn(Optional.of(competition));
        when(utilisateurRepository.findById(3)).thenReturn(Optional.of(eleveAutreNiveau));

        assertThrows(EleveNonInscritException.class,
                () -> competitionService.saisirResultat(1, 1L, 3, 7.0));

        verify(resultatCompetitionRepository, never()).save(any());
    }
}
