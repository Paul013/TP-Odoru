package org.example.tp_odoru.dao;

import org.example.tp_odoru.entities.Cours;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

/**
 * DAO pour les entités représentant les cours
 */
public interface CoursRepository extends CrudRepository<Cours, Long> {

    /**
     * Recherche des cours par niveau cible
     * @param nvCible le niveau cible
     * @return la liste des cours correspondants
     */
    List<Cours> findByNvCible(int nvCible);

    /**
     * Recherche des cours enseignés par un enseignant
     * @param numUtilisateur le numéro utilisateur de l'enseignant
     * @return la liste des cours correspondants
     */
    List<Cours> findByEnseignantNumUtilisateur(Integer numUtilisateur);
}