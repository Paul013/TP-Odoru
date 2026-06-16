package org.example.tp_odoru.metier;

import org.example.tp_odoru.dao.BadgeRepository;
import org.example.tp_odoru.dao.UtilisateurRepository;
import org.example.tp_odoru.entities.Adresse;
import org.example.tp_odoru.entities.Badge;
import org.example.tp_odoru.entities.Role;
import org.example.tp_odoru.entities.Utilisateur;
import org.example.tp_odoru.utilities.AccesInterditException;
import org.example.tp_odoru.utilities.BadgeDejaAssocieException;
import org.example.tp_odoru.utilities.BadgeDejaExistantException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BadgeServiceTest {

    @Mock
    private BadgeRepository badgeRepository;

    @Mock
    private UtilisateurRepository utilisateurRepository;

    @InjectMocks
    private BadgeService badgeService;

    private Adresse adresse;
    private Utilisateur secretaire;
    private Utilisateur eleve;

    @BeforeEach
    void setUp() {
        adresse = new Adresse("12", "Rue de la Paix", "Paris", "France");
        secretaire = new Utilisateur(Role.SECRETAIRE, 1, "Secrétaire", "Anne", "anne@test.com", "mdp", adresse, 1);
        eleve = new Utilisateur(Role.ELEVE, 2, "Dupont", "Paul", "paul@test.com", "mdp", adresse, 2);
    }

    @Test
    void associerBadge_valide_retourneBadge() {
        Badge badge = new Badge("BADGE-001", eleve);
        when(utilisateurRepository.findById(1)).thenReturn(Optional.of(secretaire));
        when(utilisateurRepository.findById(2)).thenReturn(Optional.of(eleve));
        when(badgeRepository.findByCodeBadge("BADGE-001")).thenReturn(Optional.empty());
        when(badgeRepository.findByUtilisateurNumUtilisateur(2)).thenReturn(Optional.empty());
        when(badgeRepository.save(any())).thenReturn(badge);

        Badge result = badgeService.associerBadge(1, "BADGE-001", 2);

        assertNotNull(result);
        verify(badgeRepository).save(any());
    }

    @Test
    void associerBadge_parUnEleve_leveAccesInterdit() {
        Utilisateur eleveActeur = new Utilisateur(Role.ELEVE, 3, "Martin", "Luc", "luc@test.com", "mdp", adresse, 1);
        when(utilisateurRepository.findById(3)).thenReturn(Optional.of(eleveActeur));

        assertThrows(AccesInterditException.class,
                () -> badgeService.associerBadge(3, "BADGE-001", 2));

        verify(badgeRepository, never()).save(any());
    }

    @Test
    void associerBadge_codeDejaExistant_leveException() {
        Badge badgeExistant = new Badge("BADGE-001", eleve);
        when(utilisateurRepository.findById(1)).thenReturn(Optional.of(secretaire));
        when(utilisateurRepository.findById(2)).thenReturn(Optional.of(eleve));
        when(badgeRepository.findByCodeBadge("BADGE-001")).thenReturn(Optional.of(badgeExistant));

        assertThrows(BadgeDejaExistantException.class,
                () -> badgeService.associerBadge(1, "BADGE-001", 2));

        verify(badgeRepository, never()).save(any());
    }

    @Test
    void associerBadge_eleveDejaPorteurDunBadge_leveException() {
        Badge badgeExistant = new Badge("BADGE-999", eleve);
        when(utilisateurRepository.findById(1)).thenReturn(Optional.of(secretaire));
        when(utilisateurRepository.findById(2)).thenReturn(Optional.of(eleve));
        when(badgeRepository.findByCodeBadge("BADGE-001")).thenReturn(Optional.empty());
        when(badgeRepository.findByUtilisateurNumUtilisateur(2)).thenReturn(Optional.of(badgeExistant));

        assertThrows(BadgeDejaAssocieException.class,
                () -> badgeService.associerBadge(1, "BADGE-001", 2));

        verify(badgeRepository, never()).save(any());
    }
}
