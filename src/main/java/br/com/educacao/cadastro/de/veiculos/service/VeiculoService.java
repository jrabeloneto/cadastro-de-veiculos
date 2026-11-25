package br.com.educacao.cadastro.de.veiculos.service;

import br.com.educacao.cadastro.de.veiculos.transfer.VeiculoRequest;
import br.com.educacao.cadastro.de.veiculos.transfer.VeiculoResponse;
import br.com.educacao.cadastro.de.veiculos.domain.Veiculo;
import br.com.educacao.cadastro.de.veiculos.exception.ResourceNotFoundException;
import br.com.educacao.cadastro.de.veiculos.repository.VeiculoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VeiculoService {

    private final VeiculoRepository veiculoRepository;

    public VeiculoService(VeiculoRepository veiculoRepository) {
        this.veiculoRepository = veiculoRepository;
    }

    public VeiculoResponse criar(VeiculoRequest dados) {
        Veiculo salvo = veiculoRepository.save(dados.paraEntidade());
        return VeiculoResponse.de(salvo);
    }

    public List<VeiculoResponse> listarTodos() {
        return veiculoRepository.findAll().stream()
                .map(VeiculoResponse::de)
                .toList();
    }

    public VeiculoResponse buscarPorId(Long id) {
        return VeiculoResponse.de(encontrarPorId(id));
    }

    public VeiculoResponse atualizar(Long id, VeiculoRequest dados) {
        Veiculo existente = encontrarPorId(id);
        existente.setPlaca(dados.placa());
        existente.setMarca(dados.marca());
        existente.setModelo(dados.modelo());
        existente.setQuilometragem(dados.quilometragem());

        Veiculo atualizado = veiculoRepository.save(existente);
        return VeiculoResponse.de(atualizado);
    }

    public void excluir(Long id) {
        veiculoRepository.delete(encontrarPorId(id));
    }

    private Veiculo encontrarPorId(Long id) {
        return veiculoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Veículo não encontrado com o ID: " + id
                ));
    }
}
