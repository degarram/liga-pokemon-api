package es.daw.pokemonleagueapi.dto;

import java.time.LocalDate;

public record PokemonResponse(
        Long id,
        String species,
        String nickname,
        Integer level,
        LocalDate captureDate,
        String trainer) {
}
