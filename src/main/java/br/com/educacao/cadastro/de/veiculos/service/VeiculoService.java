package br.com.educacao.cadastro.de.veiculos.service;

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

    public Veiculo criar(Veiculo veiculo) {
        veiculo.setId(null);
        return veiculoRepository.save(veiculo);
    }

    public List<Veiculo> listarTodos() {
        return veiculoRepository.findAll();
    }

    public Veiculo buscarPorId(Long id) {
        return veiculoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Veículo não encontrado com o ID: " + id
                ));
    }

    public Veiculo atualizar(Long id, Veiculo dadosAtualizados) {
        Veiculo veiculoExistente = buscarPorId(id);

        veiculoExistente.setPlaca(dadosAtualizados.getPlaca());
        veiculoExistente.setMarca(dadosAtualizados.getMarca());
        veiculoExistente.setModelo(dadosAtualizados.getModelo());
        veiculoExistente.setQuilometragem(dadosAtualizados.getQuilometragem());

        return veiculoRepository.save(veiculoExistente);
    }

    public void excluir(Long id) {
        Veiculo veiculo = buscarPorId(id);
        veiculoRepository.delete(veiculo);
    }
}
