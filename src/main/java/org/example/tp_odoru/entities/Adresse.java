package org.example.tp_odoru.entities;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
public class Adresse {

    @NotBlank
    private String numRue;

    @NotBlank
    private String nomRue;

    @NotBlank
    private String ville;

    @NotBlank
    private String pays;

    public Adresse(String numRue, String nomRue, String ville, String pays) {
        this.numRue = numRue;
        this.nomRue = nomRue;
        this.ville = ville;
        this.pays = pays;
    }
}