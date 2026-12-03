package es.daw.pokemonleagueapi.service;

import es.daw.pokemonleagueapi.entity.Trainer;
import es.daw.pokemonleagueapi.exception.ResourceNotFoundException;
import es.daw.pokemonleagueapi.repository.TrainerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TrainerService {

    private final TrainerRepository trainerRepository;

    public List<Trainer> listAll() {
        return trainerRepository.findAll();
    }

    public Trainer findById(Long id) {
        return trainerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Trainer not found with id: " + id));
    }
}
