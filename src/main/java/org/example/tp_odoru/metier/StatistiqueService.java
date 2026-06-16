package org.example.tp_odoru.metier;

import org.example.tp_odoru.dao.CoursRepository;
import org.example.tp_odoru.dao.PresenceRepository;
import org.example.tp_odoru.entities.Cours;
import org.example.tp_odoru.entities.Presence;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StatistiqueService {

    private final CoursRepository coursRepository;
    private final PresenceRepository presenceRepository;

    public StatistiqueService(CoursRepository coursRepository,
                              PresenceRepository presenceRepository) {
        this.coursRepository = coursRepository;
        this.presenceRepository = presenceRepository;
    }

    public long getNombreCours() {
        long count = 0;
        for (Cours cours : coursRepository.findAll()) {
            count++;
        }
        return count;
    }

    public double getMoyenneElevesPresentsParCours() {
        long nbCours = 0;
        long totalPresences = 0;

        for (Cours cours : coursRepository.findAll()) {
            nbCours++;
            List<Presence> presences = presenceRepository.findAllByCoursId(cours.getId());
            totalPresences += presences.size();
        }

        if (nbCours == 0) {
            return 0.0;
        }

        return (double) totalPresences / nbCours;
    }
}