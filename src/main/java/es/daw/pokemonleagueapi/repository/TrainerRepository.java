package es.daw.pokemonleagueapi.repository;

import es.daw.pokemonleagueapi.entity.Trainer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrainerRepository extends JpaRepository<Trainer, Long> {
}