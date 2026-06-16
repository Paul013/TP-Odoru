package org.example.tp_odoru.metier;

import org.example.tp_odoru.dao.CoursRepository;
import org.example.tp_odoru.dao.PresenceRepository;
import org.example.tp_odoru.dao.UtilisateurRepository;
import org.example.tp_odoru.entities.Adresse;
import org.example.tp_odoru.entities.Cours;
import org.example.tp_odoru.entities.Role;
import org.example.tp_odoru.entities.Utilisateur;
import org.example.tp_odoru.utilities.AccesInterditException;
import org.example.tp_odoru.utilities.DateInvalideException;
import org.example.tp_odoru.utilities.NiveauInvalideException;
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
class CoursServiceTest {

    @Mock
    private CoursRepository coursRepository;

    @Mock
    private UtilisateurRepository utilisateurRepository;

    @Mock
    private PresenceRepository presenceRepository;

    @InjectMocks
    private CoursService coursService;

    private Adresse adresse;
    private LocalDateTime dateFuture;

    @BeforeEach
    void setUp() {
        adresse = new Adresse("12", "Rue de la Paix", "Paris", "France");
        dateFuture = LocalDateTime.now().plusDays(10);
    }

    @Test
    void creerCours_valide_retourneCours() {
        Utilisateur enseignant = new Utilisateur(Role.ENSEIGNANT, 1, "Prof", "Jean", "jean@test.com", "mdp", adresse, 3);
        Cours cours = new Cours("Kata", 2, "Dojo", 90, dateFuture, enseignant);
        when(utilisateurRepository.findById(1)).thenReturn(Optional.of(enseignant));
        when(coursRepository.save(any())).thenReturn(cours);

        Cours result = coursService.creerCours(1, "Kata", 2, "Dojo", 90, dateFuture, 1);

        assertNotNull(result);
        verify(coursRepository).save(any());
    }

    @Test
    void creerCours_parUnEleve_leveAccesInterdit() {
        Utilisateur eleve = new Utilisateur(Role.ELEVE, 1, "Dupont", "Paul", "paul@test.com", "mdp", adresse, 2);
        when(utilisateurRepository.findById(1)).thenReturn(Optional.of(eleve));

        assertThrows(AccesInterditException.class,
                () -> coursService.creerCours(1, "Kata", 2, "Dojo", 90, dateFuture, 1));

        verify(coursRepository, never()).save(any());
    }

    @Test
    void creerCours_dateTropProche_leveDateInvalide() {
        Utilisateur enseignant = new Utilisateur(Role.ENSEIGNANT, 1, "Prof", "Jean", "jean@test.com", "mdp", adresse, 3);
        when(utilisateurRepository.findById(1)).thenReturn(Optional.of(enseignant));
        LocalDateTime dateTropProche = LocalDateTime.now().plusDays(3);

        assertThrows(DateInvalideException.class,
                () -> coursService.creerCours(1, "Kata", 2, "Dojo", 90, dateTropProche, 1));

        verify(coursRepository, never()).save(any());
    }

    @Test
    void creerCours_niveauEnseignantInsuffisant_leveNiveauInvalide() {
        Utilisateur president = new Utilisateur(Role.PRESIDENT, 1, "Pres", "Jean", "jean@test.com", "mdp", adresse, 5);
        Utilisateur enseignantFaible = new Utilisateur(Role.ENSEIGNANT, 2, "Prof", "Marc", "marc@test.com", "mdp", adresse, 2);
        when(utilisateurRepository.findById(1)).thenReturn(Optional.of(president));
        when(utilisateurRepository.findById(2)).thenReturn(Optional.of(enseignantFaible));

        assertThrows(NiveauInvalideException.class,
                () -> coursService.creerCours(1, "Kata avancé", 5, "Dojo", 90, dateFuture, 2));

        verify(coursRepository, never()).save(any());
    }
}
