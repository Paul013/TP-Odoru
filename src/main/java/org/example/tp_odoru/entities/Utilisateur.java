package org.example.tp_odoru.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, unique = true, name = "numUtilisateur")
    private Integer numUtilisateur;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @NotBlank
    @Column(nullable = false)
    private String nom;

    @NotBlank
    @Column(nullable = false)
    private String prenom;

    @Email(message = "Format d'email invalide")
    @Pattern(
            regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",
            message = "Email invalide"
    )
    @NotBlank(message = "L'email est obligatoire")
    @Column(nullable = false, unique = true)
    private String email;

    @NotBlank
    @Column(nullable = false)
    private String mdp;

    @Embedded
    @Valid
    private Adresse adresse;

    @Min(1)
    @Max(5)
    @Column(nullable = false)
    private int nvExpertise;

    /**
     * Sessions enseignées par cet utilisateur
     */
    @OneToMany(mappedBy = "enseignant")
    @JsonIgnore
    private List<Session> sessionsEnseignees = new ArrayList<>();

    /**
     * Présences réelles de l'utilisateur aux cours (badgeage)
     */
    @OneToMany(mappedBy = "eleve", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Presence> presences = new ArrayList<>();

    /**
     * Badge associé à l'utilisateur
     */
    @OneToOne(mappedBy = "utilisateur", cascade = CascadeType.ALL)
    @JsonIgnore
    private Badge badge;

    /**
     * Résultats de compétition de l'utilisateur
     */
    @OneToMany(mappedBy = "utilisateur", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<ResultatCompetition> resultatsCompetition = new ArrayList<>();

    public Utilisateur(Role role, Integer numUtilisateur, String nom, String prenom,
                       String email, String mdp, Adresse adresse, int nvExpertise) {
        this.role = role;
        this.numUtilisateur = numUtilisateur;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.mdp = mdp;
        this.adresse = adresse;
        this.nvExpertise = nvExpertise;
    }
}