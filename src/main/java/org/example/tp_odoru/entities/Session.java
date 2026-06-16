package org.example.tp_odoru.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Getter
@Setter
@NoArgsConstructor
public abstract class Session {
//Note : un élève est automatiquement inscrit aux sessions qui correspondent à son nv d'expertise
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String titre;

    @Min(1)
    @Max(5)
    @Column(nullable = false)
    private int nvCible;

    @NotBlank
    @Column(nullable = false)
    private String lieu;

    @Positive
    @Column(nullable = false)
    private int dureeMinutes;

    @Column(nullable = false)
    private LocalDateTime date;

    /**
     * Enseignant responsable de la session
     */
    @ManyToOne
    @JoinColumn(name = "enseignant_id", nullable = false)
    private Utilisateur enseignant;

    public Session(String titre, int nvCible, String lieu, int dureeMinutes,
                   LocalDateTime date, Utilisateur enseignant) {
        this.titre = titre;
        this.nvCible = nvCible;
        this.lieu = lieu;
        this.dureeMinutes = dureeMinutes;
        this.date = date;
        this.enseignant = enseignant;
    }
}