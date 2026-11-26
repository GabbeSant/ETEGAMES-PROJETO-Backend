package br.edu.ete.config;
import br.edu.ete.model.*;
import br.edu.ete.repository.*;
import java.math.BigDecimal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class DadosIniciais {
    @Bean CommandLineRunner popular(CategoriaRepository categorias, JogoRepository jogos, UsuarioRepository usuarios) {
        return args -> {
            Categoria categoria = new Categoria(); categoria.setNome("Aventura"); categorias.save(categoria);
            Jogo jogo = new Jogo(); jogo.setTitulo("Half-Life 3"); jogo.setDescricao("Na ETE, finalmente existe."); jogo.setPreco(new BigDecimal("59.90")); jogo.setCategoria(categoria); jogos.save(jogo);
            Usuario jogador = new Usuario(); jogador.setUsername("jogador"); jogador.getCarteira().setSaldo(new BigDecimal("100.00")); usuarios.save(jogador);
        };
    }
}
