package br.unipar.devbackend.atividadedaprova.repository;

import br.unipar.devbackend.atividadedaprova.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
