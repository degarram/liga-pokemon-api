package es.daw.pokemonleagueapi.repository;

import es.daw.pokemonleagueapi.entity.Pokemon;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PokemonRepository extends JpaRepository<Pokemon, Long> {
    List<Pokemon> findByTrainerId(Long trainerId);
}
