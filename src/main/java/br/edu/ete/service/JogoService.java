package br.edu.ete.service;

import br.edu.ete.model.Jogo;
import br.edu.ete.dto.JogoRequest;
import br.edu.ete.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class JogoService {

    private final JogoRepository repository;
    private final CategoriaRepository categorias;
    private final UsuarioRepository usuarios;

    public JogoService(JogoRepository repository,
                       CategoriaRepository categorias,
                       UsuarioRepository usuarios) {
        this.repository = repository;
        this.categorias = categorias;
        this.usuarios = usuarios;
    }

    public List<Jogo> listar() {
        return repository.findAll();
    }

    public Jogo buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Jogo inexistente"));
    }

    public List<Jogo> pesquisar(String titulo) {
        return repository.findByTituloContainingIgnoreCase(titulo);
    }

    public Jogo cadastrar(JogoRequest request) {
        Jogo jogo = new Jogo();

        jogo.setTitulo(request.titulo());
        jogo.setDescricao(request.descricao());
        jogo.setPreco(request.preco());

        jogo.setCategoria(categorias.findById(request.categoriaId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Categoria inexistente")));

        return repository.save(jogo);
    }

    public Jogo atualizar(Long id, JogoRequest request) {
        Jogo jogo = buscar(id);

        jogo.setTitulo(request.titulo());
        jogo.setDescricao(request.descricao());
        jogo.setPreco(request.preco());

        jogo.setCategoria(categorias.findById(request.categoriaId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Categoria inexistente")));

        return repository.save(jogo);
    }

    public void excluir(Long id) {
        Jogo jogo = buscar(id);

        if (usuarios.existsByJogos_Id(id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Jogo ja adquirido por um usuario");
        }

        repository.delete(jogo);
    }
}
