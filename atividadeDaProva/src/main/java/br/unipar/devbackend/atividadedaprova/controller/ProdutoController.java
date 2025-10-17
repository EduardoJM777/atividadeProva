package br.unipar.devbackend.atividadedaprova.controller;

import br.unipar.devbackend.atividadedaprova.model.Produto;
import br.unipar.devbackend.atividadedaprova.service.ProdutoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService){
        this.produtoService = produtoService;
    }

    @PostMapping
    public ResponseEntity<Produto> gravar(@RequestBody Produto produto){
        Produto produtoNovo = produtoService.gravar(produto);
        return ResponseEntity.ok(produtoNovo);
    }

    @GetMapping
    public List<Produto> listarTodos(@RequestParam(required = false) String nome) {
        return produtoService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarPorId(@PathVariable Long id) {
        Produto produto = produtoService.buscarPorId(id);
        return ResponseEntity.ok(produto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizar(@PathVariable Long id, @RequestBody Produto produto){
        Produto produtoUpdate = produtoService.update(id, produto);

        return  ResponseEntity.ok(produtoUpdate);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable Long id) {
        produtoService.deletar(id);
        return ResponseEntity.noContent().build();
    }

}
