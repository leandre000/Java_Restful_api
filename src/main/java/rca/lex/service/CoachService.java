package rca.lex.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import rca.lex.entity.Coach;
import rca.lex.repository.CoachRepository;

import java.util.List;
import java.util.Optional;

@Service
public class CoachService {

    private final CoachRepository coachRepository;

    @Autowired
    public CoachService(CoachRepository coachRepository) {
        this.coachRepository = coachRepository;
    }

    public List<Coach> getAllCoaches() {
        return coachRepository.findAll();
    }

    public Optional<Coach> getCoachById(Long id) {
        return coachRepository.findById(id);
    }

    public Coach createCoach(Coach coach) {
        return coachRepository.save(coach);
    }

    public Coach updateCoach(Long id, Coach updatedCoach) {
        return coachRepository.findById(id).map(coach -> {
            coach.setName(updatedCoach.getName());
            coach.setTeam(updatedCoach.getTeam());
            return coachRepository.save(coach);
        }).orElse(null);
    }

    public void deleteCoach(Long id) {
        coachRepository.deleteById(id);
    }
}
