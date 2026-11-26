package br.edu.ete.controller;
import br.edu.ete.model.Jogo;
import br.edu.ete.dto.JogoRequest;
import br.edu.ete.service.JogoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;
@RestController
@RequestMapping("/api/jogos")
public class JogoController {
    private final JogoService service;
    public JogoController(JogoService service) { this.service = service; }
    @GetMapping public List<Jogo> listar() { return service.listar(); }
    @GetMapping("/{id}") public Jogo buscar(@PathVariable Long id) { return service.buscar(id); }
    @GetMapping("/busca") public List<Jogo> pesquisar(@RequestParam String titulo) { return service.pesquisar(titulo); }
    @PostMapping public ResponseEntity<Jogo> cadastrar(@Valid @RequestBody JogoRequest request) {
        Jogo salvo = service.cadastrar(request);
        return ResponseEntity.created(URI.create("/api/jogos/" + salvo.getId())).body(salvo);
    }
    // TODO: PUT e DELETE.

}
