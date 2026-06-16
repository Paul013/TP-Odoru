package org.example.tp_odoru.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Competition extends Session {

    @OneToMany(mappedBy = "competition", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ResultatCompetition> resultats = new ArrayList<>();

    public Competition(String titre, int nvCible, String lieu, int dureeMinutes,
                       LocalDateTime date, Utilisateur enseignant) {
        super(titre, nvCible, lieu, dureeMinutes, date, enseignant);
    }
}