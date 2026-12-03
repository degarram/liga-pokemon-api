package es.daw.ligapokemonapi.service;

import es.daw.ligapokemonapi.entity.Pokemon;
import es.daw.ligapokemonapi.exception.RecursoNoEncontradoException;
import es.daw.ligapokemonapi.repository.EntrenadorRepository;
import es.daw.ligapokemonapi.repository.PokemonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PokemonService {

    private final PokemonRepository pokemonRepository;
    private final EntrenadorRepository entrenadorService;

    public List<Pokemon> listAll() {
        return pokemonRepository.findAll();
    }

    public Pokemon findById(Long id) {
        return pokemonRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el Pokémon con id " + id));
    }

    public List<Pokemon> findByEntrenadorId(Long entrenadorId) {
        if(!entrenadorService.existsById(entrenadorId)) {
            throw new RecursoNoEncontradoException("No existe el entrenador con id " + entrenadorId);
        }
        return pokemonRepository.findByEntrenadorId(entrenadorId);
    }
}
