# ETE — Steam 2
Base didatica para o trabalho de Backend. Java 21, Spring Boot 3.4.5, Maven, H2, JPA, Validation, JWT, JUnit 5 e Mockito.

## Executar
Abra o pom.xml no IntelliJ e selecione JDK 21. No Windows: `mvnw.cmd clean test` e `mvnw.cmd spring-boot:run` (PowerShell: `./mvnw.cmd`). Linux: `./mvnw clean test` e `./mvnw spring-boot:run`. Se houver Maven instalado, use `mvn`.

## Testar no Postman
- GET http://localhost:8080/api/jogos (publico; jogo inicial Half-Life 3)
- GET /api/categorias (publico; consulte o ID)
- POST /api/auth/login com JSON `{"username":"admin","password":"Admin@123"}` ou `{"username":"jogador","password":"Jogador@123"}`.
- Use o token retornado no Authorization > Bearer Token.
- POST /api/jogos com token admin e JSON `{"titulo":"Portal 3","descricao":"Demo","preco":49.90,"categoriaId":1}`. Jogador deve receber 403; sem token, 401; titulo vazio, 400 com token admin.

## Implementar em equipe
1. JogoService/JogoController: PUT e DELETE (200, 204, 404; proteger jogos adquiridos).
2. CompraService: implementar compra transacional, usuario identificado pelo JWT, saldo suficiente e duplicidade. Criar CompraController e GET biblioteca.
3. Carteira: consulta e deposito simulado com DTO validado; nunca usar usuarioId recebido do cliente para decidir identidade.
4. Testes Mockito: compra valida, saldo insuficiente, duplicidade, jogo inexistente e deposito invalido.
5. Rodar CI e ensaiar demonstracao.

## Decisoes da base
- AuthController e SecurityConfig adaptados da BankAPI DevOps: usuarios de demonstracao em memoria, scopes admin/user, JWT HS256, BCrypt e sessao stateless. Usuario JPA guarda perfil/biblioteca, nao credenciais. Cadastro/login com usuarios persistidos fica como extensao; nao existe endpoint de cadastro nesta base.
- StoreAPI: CRUD parcial, DTO record e Bean Validation. BookHub: relacionamentos 1:1, 1:N, N:1 e N:N, dados iniciais. BankAPI: testes e pipeline.
- H2 em memoria: dados reiniciam. Console H2 desativado por seguranca; se necessario habilitar apenas em perfil local e configurar acesso separado.
- Credenciais e segredo de exemplo sao exclusivamente didaticos, nunca publicar esta configuracao em producao. Defina APP_JWT_SECRET para outro ambiente.
- OAuth2 Resource Server valida JWT; nao e um servidor OAuth2 completo.
- Esta base ainda nao implementa compras, depositos, biblioteca, cadastro de usuarios ou CRUD completo.
- Antes de apresentar: executar testes e validar manualmente os endpoints. O CI so executa depois de publicar no GitHub.
Seco Seco
Feito pela resenha e pelo aprendizado.
