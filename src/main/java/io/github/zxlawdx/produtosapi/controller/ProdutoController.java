package io.github.zxlawdx.produtosapi.controller;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import io.github.zxlawdx.produtosapi.model.Produto;
import io.github.zxlawdx.produtosapi.repository.ProdutoRepository;


@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private ProdutoRepository produtoRepository;
    public ProdutoController(ProdutoRepository produtoRepository){
        this.produtoRepository = produtoRepository;
    }

    @GetMapping("/{id}")
    public Produto obterPorId(@PathVariable("id") String id){
        return produtoRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deletarPorId(@PathVariable String id){
        produtoRepository.deleteById(id);
    }


    @PostMapping
    public Produto salvar(@RequestBody Produto produto){
        System.out.println("Produto recebido: " + produto); 
        produtoRepository.save(produto);
        return produto;
    }

    @PutMapping("{id}")
    public void atualizar(@PathVariable("id") String id, 
    @RequestBody Produto produto){
        produto.setId(id);
        produtoRepository.save(produto);
    }

    @GetMapping
    public List<Produto> buscar(@RequestParam("nome") String nome){
        return produtoRepository.findByNome(nome);
    }   
}
