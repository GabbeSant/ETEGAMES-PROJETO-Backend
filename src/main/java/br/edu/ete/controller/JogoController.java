package br.edu.ete.controller;
import br.edu.ete.model.Jogo;
import br.edu.ete.dto.JogoRequest;
import br.edu.ete.model.Usuario;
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
    // Lista dos jogos trazida pelo sistema
    @GetMapping public List<Jogo> listar() { return service.listar(); }
    //Buscando o jogo pelo id na busca do jogo
    @GetMapping("/{id}") public Jogo buscar(@PathVariable Long id) { return service.buscar(id); }
    //Pesquisando o jogo pela pesquisa na plataforma
    @GetMapping("/busca") public List<Jogo> pesquisar(@RequestParam String titulo) { return service.pesquisar(titulo); }
    //Cadastrando um jogo dentro da plataforma pelo service
    @PostMapping public ResponseEntity<Jogo> cadastrar(@Valid @RequestBody JogoRequest request) {
        Jogo salvo = service.cadastrar(request);
        return ResponseEntity.created(URI.create("/api/jogos/" + salvo.getId())).body(salvo);
    }
    //Atualizando o nome do jogo pelo id
    @PutMapping("/{id}")
    public ResponseEntity<Jogo> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody JogoRequest request) {

        return ResponseEntity.ok(service.atualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
    // TODO: PUT e DELETE.

}
