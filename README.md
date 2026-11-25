# Cadastro de Veículos - Questão 06

API REST desenvolvida com Java, Spring Boot, Spring Data JPA, MySQL, Bean Validation e SpringDoc OpenAPI.

## Requisitos locais

- JDK 25
- MySQL Server
- Maven Wrapper incluído (`mvnw.cmd` no Windows)

## Configuração

1. Instale e inicie o MySQL Server. Não é necessário criar banco ou tabela manualmente no Workbench.
2. Abra `src/main/resources/application.properties` e ajuste `spring.datasource.username` e `spring.datasource.password` para o usuário e a senha do seu MySQL local. O valor `PASSWORD` é um exemplo e deve ser trocado pela senha correta.
3. A URL usa `createDatabaseIfNotExist=true`; ao iniciar a aplicação, o driver cria o banco `cadastro_veiculos` caso ele ainda não exista. O Hibernate cria/atualiza a tabela `veiculos` por causa de `spring.jpa.hibernate.ddl-auto=update`.
4. Abra o projeto pelo `pom.xml` no IntelliJ e execute `CadastroDeVeiculosApplication`.
5. Use o MySQL Workbench apenas para consultar o banco e os dados, por exemplo: `USE cadastro_veiculos;`, `SHOW TABLES;` e `SELECT * FROM veiculos;`. Os registros são criados pelas chamadas `POST /veiculos`, sem dados de demonstração inseridos automaticamente.

## Endpoints

| Método | Rota | Resultado esperado |
|---|---|---|
| POST | `http://localhost:8080/veiculos` | 201 Created |
| GET | `http://localhost:8080/veiculos` | 200 OK |
| GET | `http://localhost:8080/veiculos/{id}` | 200 OK ou 404 Not Found |
| PUT | `http://localhost:8080/veiculos/{id}` | 200 OK, 400 Bad Request ou 404 Not Found |
| DELETE | `http://localhost:8080/veiculos/{id}` | 204 No Content ou 404 Not Found |

O controller mantém as cinco rotas CRUD em métodos curtos. Os formatos da API ficam no pacote `transfer`, em dois arquivos separados: `VeiculoRequest.java` representa os dados recebidos e `VeiculoResponse.java` representa os dados devolvidos. O service converte entre esses formatos e a entidade `Veiculo`. O Swagger continua disponível e gera a documentação das rotas a partir do controller, sem exemplos detalhados escritos em anotações.

Os campos `placa`, `marca` e `modelo` são obrigatórios. `quilometragem` é obrigatória e deve ser maior ou igual a zero.

### Formato dos erros

As respostas de erro incluem o status HTTP, o tipo do erro, a mensagem e o caminho solicitado. Erros de validação também mostram os campos inválidos.

Exemplo `404 Not Found`:

```json
{
  "status": 404,
  "erro": "404 Not Found",
  "mensagem": "Veículo não encontrado com o ID: 999999",
  "caminho": "/veiculos/999999"
}
```

Exemplo `400 Bad Request`:

```json
{
  "status": 400,
  "erro": "400 Bad Request",
  "mensagem": "Um ou mais campos enviados são inválidos.",
  "campos": {
    "quilometragem": "A quilometragem deve ser igual ou maior que zero"
  },
  "caminho": "/veiculos"
}
```

## Swagger UI

Com a aplicação em execução, abra `http://localhost:8080/swagger-ui/index.html`. Em **GET /veiculos**, clique em **Try it out** e **Execute** para consultar a lista atual do banco; execute novamente após cadastrar ou excluir um veículo para atualizar o resultado. O documento OpenAPI em JSON fica em `http://localhost:8080/v3/api-docs` e descreve a API, não os registros atuais.

## Bruno

Abra a pasta `bruno-cadastro-veiculos` como coleção. Ela contém as cinco operações CRUD principais: cadastrar, listar, buscar por ID, atualizar e excluir. Depois do cadastro, copie o `id` retornado e atualize `veiculoId` em `environments/local.bru` antes de executar as operações que usam esse identificador. As validações de dados inválidos continuam implementadas na API, mas não aparecem como requisições separadas nesta coleção básica.
