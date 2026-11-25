# Bruno — Cadastro de Veículos

Esta coleção contém somente as cinco operações CRUD principais:

1. `POST /veiculos` — cadastrar um veículo.
2. `GET /veiculos` — listar os veículos cadastrados.
3. `GET /veiculos/{id}` — buscar um veículo pelo ID.
4. `PUT /veiculos/{id}` — atualizar um veículo.
5. `DELETE /veiculos/{id}` — excluir um veículo.

## Como executar

1. No Bruno, abra esta pasta como uma coleção e selecione o ambiente `local`.
2. Inicie a aplicação Spring Boot. O ambiente usa `http://localhost:8080`.
3. Execute `01-cadastrar-veiculo` e copie o `id` retornado.
4. Abra `environments/local.bru`, substitua o valor de `veiculoId` pelo ID copiado e salve.
5. Execute a listagem e, em seguida, a busca por ID e a atualização. Execute a exclusão por último, pois ela remove o registro.

Se cadastrar outro veículo, atualize `veiculoId` com o novo ID antes de buscar, atualizar ou excluir.
