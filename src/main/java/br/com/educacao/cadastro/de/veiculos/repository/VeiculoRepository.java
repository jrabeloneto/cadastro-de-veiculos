package br.com.educacao.cadastro.de.veiculos.repository;

import br.com.educacao.cadastro.de.veiculos.domain.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {
}
