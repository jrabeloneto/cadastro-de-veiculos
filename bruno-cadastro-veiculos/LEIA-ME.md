# Bruno — Cadastro de Veículos (Questão 06)

## Importar e executar
1. No Bruno, use **Open Collection** e selecione esta pasta.
2. Selecione o ambiente **local**. Ele aponta para `http://localhost:8080`.
3. Inicie o Spring Boot antes de enviar as requisições.
4. Execute `01-cadastrar-veiculo` e copie o `id` da resposta.
5. Atualize `veiculoId` em `environments/local.bru` com o ID real e salve o ambiente.
6. Execute as requisições 02–06. A requisição 07 consulta o mesmo ID depois da exclusão e deve retornar 404.

O valor inicial `0` é apenas um marcador para evitar que as requisições usem acidentalmente o ID de outro registro. Os casos 08–10 são independentes e devem retornar 400.

Cada requisição contém uma asserção de status esperado; o resultado deve ser conferido ao executar a coleção contra a API local.
