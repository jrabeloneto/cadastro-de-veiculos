package br.com.educacao.cadastro.de.veiculos.transfer;

import br.com.educacao.cadastro.de.veiculos.domain.Veiculo;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/** Dados recebidos pela API para cadastrar ou atualizar um veículo. */
public record VeiculoRequest(
        @NotBlank(message = "A placa é obrigatória")
        String placa,

        @NotBlank(message = "A marca é obrigatória")
        String marca,

        @NotBlank(message = "O modelo é obrigatório")
        String modelo,

        @NotNull(message = "A quilometragem é obrigatória")
        @Min(value = 0, message = "A quilometragem deve ser igual ou maior que zero")
        Integer quilometragem
) {
    public Veiculo paraEntidade() {
        return new Veiculo(null, placa, marca, modelo, quilometragem);
    }
}
