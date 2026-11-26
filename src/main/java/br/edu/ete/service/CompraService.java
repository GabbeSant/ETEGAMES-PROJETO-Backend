package br.edu.ete.service;
import org.springframework.stereotype.Service;
@Service
public class CompraService {
    // TODO: injetar UsuarioRepository e JogoRepository.
    // TODO: metodo @Transactional comprar(String username, Long jogoId).
    // Buscar usuario pelo username do JWT, buscar jogo, impedir duplicidade,
    // verificar saldo, debitar e adicionar jogo a biblioteca.
}
