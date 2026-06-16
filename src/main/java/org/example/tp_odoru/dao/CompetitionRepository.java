package org.example.tp_odoru.dao;

import org.example.tp_odoru.entities.Competition;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

/**
 * DAO pour les entités représentant les compétitions
 */
public interface CompetitionRepository extends CrudRepository<Competition, Long> {

    /**
     * Recherche des compétitions par niveau cible
     * @param nvCible le niveau cible
     * @return la liste des compétitions correspondantes
     */
    List<Competition> findByNvCible(int nvCible);

    /**
     * Recherche des compétitions encadrées par un enseignant
     * @param numUtilisateur le numéro utilisateur de l'enseignant
     * @return la liste des compétitions correspondantes
     */
    List<Competition> findByEnseignantNumUtilisateur(int numUtilisateur);
}