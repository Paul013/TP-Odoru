package org.example.tp_odoru.dao;

import jakarta.validation.constraints.NotBlank;
import org.example.tp_odoru.entities.Presence;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

/**
 * DAO pour les entités représentant les présences aux cours
 */
public interface PresenceRepository extends CrudRepository<Presence, Long> {

    /**
     * Recherche toutes les présences d'un élève
     * @param numUtilisateur le numéro utilisateur de l'élève
     * @return la liste des présences
     */
    List<Presence> findAllByEleveNumUtilisateur(Integer numUtilisateur);

    /**
     * Recherche toutes les présences d'un cours
     * @param coursId l'identifiant du cours
     * @return la liste des présences
     */
    List<Presence> findAllByCoursId(Long coursId);

    /**
     * Recherche la présence d'un élève pour un cours donné
     * @param numUtilisateur le numéro utilisateur de l'élève
     * @param coursId l'identifiant du cours
     * @return la présence correspondante s'il y en a une
     */
    Optional<Presence> findByEleveNumUtilisateurAndCoursId(Integer numUtilisateur, Long coursId);
}