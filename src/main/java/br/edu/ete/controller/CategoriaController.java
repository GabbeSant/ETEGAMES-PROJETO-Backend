package br.edu.ete.controller;
import br.edu.ete.model.Categoria;
import br.edu.ete.repository.CategoriaRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {
    private final CategoriaRepository repository;
    public CategoriaController(CategoriaRepository repository) { this.repository = repository; }
    @GetMapping public List<Categoria> listar() { return repository.findAll(); }
}
