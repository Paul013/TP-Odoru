package org.example.tp_odoru.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"eleve_id", "cours_id"}))
@Getter
@Setter
@NoArgsConstructor
public class Presence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Élève ayant badgé
     */
    @ManyToOne
    @JoinColumn(name = "eleve_id", referencedColumnName = "numUtilisateur", nullable = false)
    private Utilisateur eleve;

    /**
     * Cours concerné
     */
    @ManyToOne
    @JoinColumn(name = "cours_id", nullable = false)
    private Cours cours;

    /**
     * Date et heure du badgeage
     */
    @Column(nullable = false)
    private LocalDateTime dateHeureBadgeage;

    public Presence(Utilisateur eleve, Cours cours, LocalDateTime dateHeureBadgeage) {
        this.eleve = eleve;
        this.cours = cours;
        this.dateHeureBadgeage = dateHeureBadgeage;
    }
}
