package org.example.tp_odoru.dao;

import org.example.tp_odoru.entities.Badge;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

/**
 * DAO pour les entités représentant les badges
 */
public interface BadgeRepository extends CrudRepository<Badge, Long> {

    /**
     * Recherche d'un badge par son code
     * @param codeBadge le code badge
     * @return le badge correspondant s'il existe
     */
    Optional<Badge> findByCodeBadge(String codeBadge);

    /**
     * Recherche le badge associé à un utilisateur
     * @param numUtilisateur le numéro utilisateur
     * @return le badge correspondant s'il existe
     */
    Optional<Badge> findByUtilisateurNumUtilisateur(Integer numUtilisateur);
}