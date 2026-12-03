package es.daw.pokemonleagueapi.controller;

import es.daw.pokemonleagueapi.dto.PokemonResponse;
import es.daw.pokemonleagueapi.entity.Pokemon;
import es.daw.pokemonleagueapi.mapper.PokemonMapper;
import es.daw.pokemonleagueapi.service.PokemonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/pokemon")
@RequiredArgsConstructor
public class PokemonRestController {

    private final PokemonService pokemonService;
    private final PokemonMapper pokemonMapper;

    @GetMapping
    public ResponseEntity<List<PokemonResponse>> listAll() {
        List<PokemonResponse> response = new ArrayList<>();
        for (Pokemon pokemon : pokemonService.listAll()) {
            response.add(pokemonMapper.toDto(pokemon));
        }
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PokemonResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(pokemonMapper.toDto(pokemonService.findById(id)));
    }
}
