package com.example.practica5.controller;
import org.springframework.web.bind.annotation.*;
import com.example.practica5.repository.PeliculaRepository;
import com.example.practica5.entity.Pelicula;
import java.util.List;

@RestController
@RequestMapping("/api/peliculas")
public class PeliculaController {

    private final PeliculaRepository peliculaRepository;

    public PeliculaController(PeliculaRepository peliculaRepository) {
        this.peliculaRepository = peliculaRepository;
    }
    @GetMapping
    public List<Pelicula> listar() {
        return peliculaRepository.findAll();
    }

    @GetMapping("/{id}")
    public Pelicula buscar(@PathVariable Long id) {
        return peliculaRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Pelicula guardar(@RequestBody Pelicula pelicula) {
        return peliculaRepository.save(pelicula);
    }

    @PutMapping("/{id}")
    public Pelicula actualizar(@PathVariable Long id, @RequestBody Pelicula peliculaNueva) {

        Pelicula pelicula = peliculaRepository.findById(id).orElse(null);

        if (pelicula != null) {
            pelicula.setTitulo(peliculaNueva.getTitulo());
            pelicula.setDirector(peliculaNueva.getDirector());
            pelicula.setAnioLanzamiento(peliculaNueva.getAnioLanzamiento());
            pelicula.setGenero(peliculaNueva.getGenero());
            pelicula.setSinopsis(peliculaNueva.getSinopsis());

            return peliculaRepository.save(pelicula);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {

        Pelicula pelicula = peliculaRepository.findById(id).orElse(null);

        if (pelicula != null) {
            peliculaRepository.deleteById(id);
            return "Película eliminada correctamente";
        }

        return "No existe la película";
    }
}
