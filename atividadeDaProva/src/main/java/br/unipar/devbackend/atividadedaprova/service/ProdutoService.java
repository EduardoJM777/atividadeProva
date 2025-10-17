package br.unipar.devbackend.atividadedaprova.service;

import br.unipar.devbackend.atividadedaprova.model.Produto;
import br.unipar.devbackend.atividadedaprova.repository.ProdutoRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.expression.ExpressionException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository){
        this.repository = repository;
    }

    public Produto gravar(Produto produto){
        return repository.save(produto);
    }

    public List<Produto> findAll(){
        return  repository.findAll();
    }

    public Produto buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ExpressionException("Produto não encontrado com ID: " + id));
    }

    public Produto update(Long id, Produto produtoUp){

        Produto produto = this.buscarPorId(id);

        produto.setNome(produtoUp.getNome());
        produto.setPreco(produtoUp.getPreco());

        return  repository.save(produto);
    }

    @Transactional
    public void deletar(Long id) {
        if(!repository.existsById(id))
            throw new EntityNotFoundException("Produto não encontrado: " + id);

        repository.deleteById(id);
    }


}
