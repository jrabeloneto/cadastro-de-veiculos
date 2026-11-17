# Cadastro de Veículos - Questão 06

API REST desenvolvida com Java, Spring Boot, Spring Data JPA, MySQL, Bean Validation e SpringDoc OpenAPI.

## Requisitos locais

- JDK 25
- MySQL Server
- Maven Wrapper incluído (`mvnw.cmd` no Windows)

## Configuração

1. No MySQL Workbench, execute `cadastro de veiculos.sql` para criar o banco `cadastro_veiculos`.
2. Configure as variáveis de ambiente `DB_USERNAME` e `DB_PASSWORD` na configuração de execução do IntelliJ. Use as credenciais do seu MySQL local; não grave a senha neste arquivo.
3. Abra o projeto pelo `pom.xml` e execute `CadastroDeVeiculosApplication`.
4. Após iniciar a API, o Hibernate cria/atualiza a tabela `veiculos` por causa de `spring.jpa.hibernate.ddl-auto=update`.
5. Para conferir dados, execute `SELECT * FROM veiculos;` no Workbench depois de cadastrar um veículo.

## Endpoints

| Método | Rota | Resultado esperado |
|---|---|---|
| POST | `/veiculos` | 201 Created |
| GET | `/veiculos` | 200 OK |
| GET | `/veiculos/{id}` | 200 OK ou 404 Not Found |
| PUT | `/veiculos/{id}` | 200 OK, 400 Bad Request ou 404 Not Found |
| DELETE | `/veiculos/{id}` | 204 No Content ou 404 Not Found |

Os campos `placa`, `marca` e `modelo` são obrigatórios. `quilometragem` é obrigatória e deve ser maior ou igual a zero.

## Swagger UI

Com a aplicação em execução, abra `http://localhost:8080/swagger-ui/index.html`.

## Bruno

Abra a pasta `bruno-cadastro-veiculos` como coleção. Execute o cadastro, copie o `id` retornado e atualize `veiculoId` em `environments/local.bru` antes das requisições que usam o identificador. A coleção inclui casos válidos, entradas inválidas e busca após exclusão para conferir o 404.
