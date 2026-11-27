package br.edu.ete.service;

import br.edu.ete.model.Jogo;
import br.edu.ete.model.Usuario;
import br.edu.ete.repository.UsuarioRepository;
import br.edu.ete.repository.JogoRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.math.BigDecimal;
import java.util.Set;

@Service
public class CompraService {
    private final UsuarioRepository usuarios;
    private final JogoRepository jogos;

    public CompraService(UsuarioRepository usuarios,
                         JogoRepository jogos) {
        this.usuarios = usuarios;
        this.jogos = jogos;
    }
    //Metodo para encontrar ususario pelo nome dele, caso nao haja retrnar inexistente.
    private Usuario buscarUsuario(String username) {
        return usuarios.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Usuario inexistente"));
    }

    //@Transational é atomico, se alguma info da comprar faltar ele nao permite a operação.
    @Transactional
    public Jogo comprar(String username, Long jogoId) {

        Usuario usuario = buscarUsuario(username);

        Jogo jogo = jogos.findById(jogoId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Jogo inexistente"));

        if (usuario.getJogos().stream()
                .anyMatch(j -> j.getId().equals(jogoId))) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Jogo ja adquirido");
        }

        BigDecimal saldo = usuario.getCarteira().getSaldo();

        if (saldo.compareTo(jogo.getPreco()) < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Saldo insuficiente");
        }

        usuario.getCarteira()
                .setSaldo(saldo.subtract(jogo.getPreco()));

        usuario.getJogos().add(jogo);

        usuarios.save(usuario);

        return jogo;
    }

    public BigDecimal consultarSaldo(String username) {
        return buscarUsuario(username).getCarteira().getSaldo();
    }

    @Transactional
    public BigDecimal depositar(String username, BigDecimal valor) {

        if (valor == null || valor.signum() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Valor invalido");
        }

        Usuario usuario = buscarUsuario(username);

        BigDecimal novoSaldo = usuario.getCarteira()
                .getSaldo().add(valor);

        usuario.getCarteira().setSaldo(novoSaldo);

        usuarios.save(usuario);

        return novoSaldo;
    }

    @Transactional(readOnly = true)
    public Set<Jogo> biblioteca(String username) {
        return Set.copyOf(buscarUsuario(username).getJogos());
    }
}
