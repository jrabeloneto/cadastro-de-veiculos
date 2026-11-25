package br.com.educacao.cadastro.de.veiculos.transfer;

import br.com.educacao.cadastro.de.veiculos.domain.Veiculo;

/** Dados do veículo devolvidos pela API. */
public record VeiculoResponse(
        Long id,
        String placa,
        String marca,
        String modelo,
        Integer quilometragem
) {
    public static VeiculoResponse de(Veiculo veiculo) {
        return new VeiculoResponse(
                veiculo.getId(),
                veiculo.getPlaca(),
                veiculo.getMarca(),
                veiculo.getModelo(),
                veiculo.getQuilometragem()
        );
    }
}
