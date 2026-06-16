package org.example.tp_odoru.metier;

import org.example.tp_odoru.dao.BadgeRepository;
import org.example.tp_odoru.dao.CoursRepository;
import org.example.tp_odoru.dao.PresenceRepository;
import org.example.tp_odoru.entities.*;
import org.example.tp_odoru.utilities.EleveNonInscritException;
import org.example.tp_odoru.utilities.PresenceDejaEnregistreeException;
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
class PresenceServiceTest {

    @Mock
    private PresenceRepository presenceRepository;

    @Mock
    private BadgeRepository badgeRepository;

    @Mock
    private CoursRepository coursRepository;

    @InjectMocks
    private PresenceService presenceService;

    private Adresse adresse;
    private Utilisateur eleve;
    private Cours cours;
    private Badge badge;

    @BeforeEach
    void setUp() {
        adresse = new Adresse("12", "Rue de la Paix", "Paris", "France");
        Utilisateur enseignant = new Utilisateur(Role.ENSEIGNANT, 1, "Prof", "Jean", "jean@test.com", "mdp", adresse, 3);
        eleve = new Utilisateur(Role.ELEVE, 2, "Dupont", "Paul", "paul@test.com", "mdp", adresse, 2);
        cours = new Cours("Kata", 2, "Dojo", 90, LocalDateTime.now().plusDays(10), enseignant);
        badge = new Badge("BADGE-001", eleve);
    }

    @Test
    void enregistrerBadgeage_valide_retournePresence() {
        Presence presence = new Presence(eleve, cours, LocalDateTime.now());
        when(badgeRepository.findByCodeBadge("BADGE-001")).thenReturn(Optional.of(badge));
        when(coursRepository.findById(1L)).thenReturn(Optional.of(cours));
        when(presenceRepository.findByEleveNumUtilisateurAndCoursId(2, 1L)).thenReturn(Optional.empty());
        when(presenceRepository.save(any())).thenReturn(presence);

        Presence result = presenceService.enregistrerBadgeage("BADGE-001", 1L);

        assertNotNull(result);
        verify(presenceRepository).save(any());
    }

    @Test
    void enregistrerBadgeage_doubleBadgeage_leveException() {
        Presence presenceExistante = new Presence(eleve, cours, LocalDateTime.now().minusHours(1));
        when(badgeRepository.findByCodeBadge("BADGE-001")).thenReturn(Optional.of(badge));
        when(coursRepository.findById(1L)).thenReturn(Optional.of(cours));
        when(presenceRepository.findByEleveNumUtilisateurAndCoursId(2, 1L))
                .thenReturn(Optional.of(presenceExistante));

        assertThrows(PresenceDejaEnregistreeException.class,
                () -> presenceService.enregistrerBadgeage("BADGE-001", 1L));

        verify(presenceRepository, never()).save(any());
    }

    @Test
    void enregistrerBadgeage_eleveNiveauDifferent_leveException() {
        Utilisateur enseignant = new Utilisateur(Role.ENSEIGNANT, 1, "Prof", "Jean", "jean@test.com", "mdp", adresse, 5);
        Cours coursNiveau5 = new Cours("Kata expert", 5, "Dojo", 90, LocalDateTime.now().plusDays(10), enseignant);
        when(badgeRepository.findByCodeBadge("BADGE-001")).thenReturn(Optional.of(badge));
        when(coursRepository.findById(1L)).thenReturn(Optional.of(coursNiveau5));

        assertThrows(EleveNonInscritException.class,
                () -> presenceService.enregistrerBadgeage("BADGE-001", 1L));

        verify(presenceRepository, never()).save(any());
    }
}