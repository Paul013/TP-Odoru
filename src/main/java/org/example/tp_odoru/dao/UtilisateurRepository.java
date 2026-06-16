package org.example.tp_odoru.dao;

import org.example.tp_odoru.entities.Role;
import org.example.tp_odoru.entities.Utilisateur;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

/**
 * DAO pour les entités représentant les utilisateurs
 */
public interface UtilisateurRepository extends CrudRepository<Utilisateur, Integer> {

    /**
     * Recherche d'un utilisateur par email
     * @param email l'email
     * @return l'utilisateur correspondant s'il existe
     */
    Optional<Utilisateur> findByEmail(String email);

    /**
     * Recherche des utilisateurs par prénom et nom
     * @param prenom le prénom
     * @param nom le nom
     * @return la liste des utilisateurs correspondants
     */
    List<Utilisateur> findByPrenomAndNom(String prenom, String nom);

    /**
     * Recherche des utilisateurs par rôle
     * @param role le rôle
     * @return la liste des utilisateurs correspondants
     */
    List<Utilisateur> findByRole(Role role);

    /**
     * Recherche des élèves inscrits automatiquement à une session
     * par leur niveau d'expertise
     * @param role le rôle recherché (en pratique ELEVE)
     * @param nvExpertise le niveau d'expertise
     * @return la liste des utilisateurs correspondants
     */
    List<Utilisateur> findByRoleAndNvExpertise(Role role, int nvExpertise);
}