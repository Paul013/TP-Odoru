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
public class Cours extends Session {

    /**
     * Présences réelles au cours
     */
    @OneToMany(mappedBy = "cours", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Presence> presences = new ArrayList<>();

    public Cours(String titre, int nvCible, String lieu, int dureeMinutes,
                 LocalDateTime date, Utilisateur enseignant) {
        super(titre, nvCible, lieu, dureeMinutes, date, enseignant);
    }
}