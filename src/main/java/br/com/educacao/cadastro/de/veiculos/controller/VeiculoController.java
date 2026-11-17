package br.com.educacao.cadastro.de.veiculos.controller;

import br.com.educacao.cadastro.de.veiculos.domain.Veiculo;
import br.com.educacao.cadastro.de.veiculos.service.VeiculoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/veiculos")
@Tag(name = "Veículos", description = "Operações para cadastro e gerenciamento de veículos")
public class VeiculoController {

    private final VeiculoService veiculoService;

    public VeiculoController(VeiculoService veiculoService) {
        this.veiculoService = veiculoService;
    }

    @PostMapping
    @Operation(summary = "Cadastrar veículo", description = "Cadastra um novo veículo na frota.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Veículo cadastrado com sucesso.",
                    content = @Content(mediaType = "application/json", examples = @ExampleObject(
                            name = "Veículo cadastrado",
                            value = "{\"id\":1,\"placa\":\"ABC1D23\",\"marca\":\"Toyota\",\"modelo\":\"Corolla\",\"quilometragem\":25000}"
                    ))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Dados inválidos ou campos obrigatórios ausentes.",
                    content = @Content(mediaType = "application/json", examples = @ExampleObject(
                            value = "{\"erro\":\"Dados inválidos\",\"campos\":{\"quilometragem\":\"A quilometragem deve ser igual ou maior que zero\"}}"
                    ))
            )
    })
    public ResponseEntity<Veiculo> criar(
            @Valid
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Dados do veículo. O identificador é gerado automaticamente.",
                    content = @Content(mediaType = "application/json", examples = @ExampleObject(
                            name = "Novo veículo",
                            value = "{\"placa\":\"ABC1D23\",\"marca\":\"Toyota\",\"modelo\":\"Corolla\",\"quilometragem\":25000}"
                    ))
            )
            @RequestBody Veiculo veiculo
    ) {
        Veiculo veiculoCriado = veiculoService.criar(veiculo);
        return ResponseEntity.created(URI.create("/veiculos/" + veiculoCriado.getId()))
                .body(veiculoCriado);
    }

    @GetMapping
    @Operation(summary = "Listar veículos", description = "Retorna todos os veículos cadastrados.")
    @ApiResponse(
            responseCode = "200",
            description = "Lista de veículos retornada com sucesso.",
            content = @Content(mediaType = "application/json", examples = @ExampleObject(
                    value = "[{\"id\":1,\"placa\":\"ABC1D23\",\"marca\":\"Toyota\",\"modelo\":\"Corolla\",\"quilometragem\":25000}]"
            ))
    )
    public ResponseEntity<List<Veiculo>> listarTodos() {
        return ResponseEntity.ok(veiculoService.listarTodos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar veículo por ID", description = "Busca um veículo pelo seu identificador.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Veículo encontrado.",
                    content = @Content(mediaType = "application/json", examples = @ExampleObject(
                            value = "{\"id\":1,\"placa\":\"ABC1D23\",\"marca\":\"Toyota\",\"modelo\":\"Corolla\",\"quilometragem\":25000}"
                    ))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Veículo não encontrado.",
                    content = @Content(mediaType = "application/json", examples = @ExampleObject(
                            value = "{\"erro\":\"Recurso não encontrado\",\"mensagem\":\"Veículo não encontrado com o ID: 999\"}"
                    ))
            )
    })
    public ResponseEntity<Veiculo> buscarPorId(
            @Parameter(description = "Identificador do veículo", example = "1")
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(veiculoService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar veículo", description = "Atualiza os dados de um veículo existente.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Veículo atualizado com sucesso.",
                    content = @Content(mediaType = "application/json", examples = @ExampleObject(
                            value = "{\"id\":1,\"placa\":\"ABC1D23\",\"marca\":\"Toyota\",\"modelo\":\"Corolla Cross\",\"quilometragem\":30000}"
                    ))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Dados inválidos ou campos obrigatórios ausentes.",
                    content = @Content(mediaType = "application/json", examples = @ExampleObject(
                            value = "{\"erro\":\"Dados inválidos\",\"campos\":{\"quilometragem\":\"A quilometragem deve ser igual ou maior que zero\"}}"
                    ))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Veículo não encontrado.",
                    content = @Content(mediaType = "application/json", examples = @ExampleObject(
                            value = "{\"erro\":\"Recurso não encontrado\",\"mensagem\":\"Veículo não encontrado com o ID: 999\"}"
                    ))
            )
    })
    public ResponseEntity<Veiculo> atualizar(
            @Parameter(description = "Identificador do veículo que será atualizado", example = "1")
            @PathVariable Long id,
            @Valid
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Novos dados do veículo.",
                    content = @Content(mediaType = "application/json", examples = @ExampleObject(
                            name = "Dados atualizados",
                            value = "{\"placa\":\"ABC1D23\",\"marca\":\"Toyota\",\"modelo\":\"Corolla Cross\",\"quilometragem\":30000}"
                    ))
            )
            @RequestBody Veiculo veiculo
    ) {
        return ResponseEntity.ok(veiculoService.atualizar(id, veiculo));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir veículo", description = "Remove um veículo cadastrado pelo seu identificador.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Veículo excluído com sucesso. Sem conteúdo na resposta."),
            @ApiResponse(
                    responseCode = "404",
                    description = "Veículo não encontrado.",
                    content = @Content(mediaType = "application/json", examples = @ExampleObject(
                            value = "{\"erro\":\"Recurso não encontrado\",\"mensagem\":\"Veículo não encontrado com o ID: 999\"}"
                    ))
            )
    })
    public ResponseEntity<Void> excluir(
            @Parameter(description = "Identificador do veículo que será excluído", example = "1")
            @PathVariable Long id
    ) {
        veiculoService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
