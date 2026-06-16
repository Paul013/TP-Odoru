package org.example.tp_odoru.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        uniqueConstraints = @UniqueConstraint(columnNames = {"utilisateur_id", "competition_id"})
)
@Getter
@Setter
@NoArgsConstructor
public class ResultatCompetition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @DecimalMin(value = "1.0")
    @DecimalMax(value = "10.0")
    @Column(nullable = false)
    private Double note;

    @ManyToOne
    @JoinColumn(name = "utilisateur_id", referencedColumnName = "numUtilisateur", nullable = false)
    private Utilisateur utilisateur;

    @ManyToOne
    @JoinColumn(name = "competition_id", nullable = false)
    private Competition competition;

    public ResultatCompetition(Double note, Utilisateur utilisateur, Competition competition) {
        this.note = note;
        this.utilisateur = utilisateur;
        this.competition = competition;
    }
}