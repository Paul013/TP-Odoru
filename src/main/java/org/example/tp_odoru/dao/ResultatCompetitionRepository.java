package org.example.tp_odoru.dao;

import org.example.tp_odoru.entities.ResultatCompetition;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

/**
 * DAO pour les entités représentant les résultats de compétition
 */
public interface ResultatCompetitionRepository extends CrudRepository<ResultatCompetition, Long> {

    /**
     * Recherche tous les résultats d'un utilisateur
     * @param numUtilisateur le numéro utilisateur
     * @return la liste des résultats
     */
    List<ResultatCompetition> findAllByUtilisateurNumUtilisateur(Integer numUtilisateur);

    /**
     * Recherche tous les résultats d'une compétition
     * @param competitionId l'identifiant de la compétition
     * @return la liste des résultats
     */
    List<ResultatCompetition> findAllByCompetitionId(Long competitionId);

    /**
     * Recherche le résultat d'un utilisateur pour une compétition donnée
     * @param numUtilisateur le numéro utilisateur
     * @param competitionId l'identifiant de la compétition
     * @return le résultat correspondant s'il existe
     */
    Optional<ResultatCompetition> findByUtilisateurNumUtilisateurAndCompetitionId(int numUtilisateur, Long competitionId);
}