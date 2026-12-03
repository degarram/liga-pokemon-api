package es.daw.pokemonleagueapi.dto;

public record TrainerResponse(
        Long id,
        String name,
        String city,
        int pokemonCount) {
}
