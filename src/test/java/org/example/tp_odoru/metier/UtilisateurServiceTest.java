package org.example.tp_odoru.metier;

import org.example.tp_odoru.dao.UtilisateurRepository;
import org.example.tp_odoru.entities.Adresse;
import org.example.tp_odoru.entities.Role;
import org.example.tp_odoru.entities.Utilisateur;
import org.example.tp_odoru.utilities.EmailDejaUtiliseException;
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
class UtilisateurServiceTest {

    @Mock
    private UtilisateurRepository utilisateurRepository;

    @InjectMocks
    private UtilisateurService utilisateurService;

    private Adresse adresse;

    @BeforeEach
    void setUp() {
        adresse = new Adresse("12", "Rue de la Paix", "Paris", "France");
    }

    @Test
    void creerUtilisateur_valide_retourneUtilisateur() {
        Utilisateur u = new Utilisateur(Role.ELEVE, null, "Dupont", "Paul", "paul@test.com", "mdp", adresse, 2);
        when(utilisateurRepository.findByEmail("paul@test.com")).thenReturn(Optional.empty());
        when(utilisateurRepository.save(u)).thenReturn(u);

        Utilisateur result = utilisateurService.creerUtilisateur(u);

        assertNotNull(result);
        verify(utilisateurRepository).save(u);
    }

    @Test
    void creerUtilisateur_emailDejaUtilise_leveException() {
        Utilisateur u = new Utilisateur(Role.ELEVE, null, "Dupont", "Paul", "paul@test.com", "mdp", adresse, 2);
        when(utilisateurRepository.findByEmail("paul@test.com")).thenReturn(Optional.of(u));

        assertThrows(EmailDejaUtiliseException.class,
                () -> utilisateurService.creerUtilisateur(u));

        verify(utilisateurRepository, never()).save(any());
    }

    @Test
    void creerUtilisateur_idEnvoye_estIgnore() {
        Utilisateur u = new Utilisateur(Role.ELEVE, 999, "Dupont", "Paul", "paul@test.com", "mdp", adresse, 2);
        when(utilisateurRepository.findByEmail("paul@test.com")).thenReturn(Optional.empty());
        when(utilisateurRepository.save(any())).thenReturn(u);

        utilisateurService.creerUtilisateur(u);

        verify(utilisateurRepository).save(argThat(saved -> saved.getNumUtilisateur() == null));
    }
}
