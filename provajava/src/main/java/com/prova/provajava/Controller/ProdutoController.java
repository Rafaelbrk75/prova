package com.prova.provajava.Controller;

import com.prova.provajava.Model.ProdutoModel;
import com.prova.provajava.Service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {
    @Autowired
    private ProdutoService produtoService;

    @PostMapping
    public ResponseEntity<ProdutoModel> criarProduto(@RequestBody ProdutoModel produto){
        ProdutoModel request = produtoService.criarProduto(produto);
        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("/{id}")
                .buildAndExpand(request.getId())
                .toUri();

                return ResponseEntity.created(uri).body(request);
    }

    @GetMapping
    public ResponseEntity<List<ProdutoModel>> listarTodosOsProdutos(){
        List<ProdutoModel> request = produtoService.listarTodosOsProdutos();
       return ResponseEntity.ok().body(request);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<ProdutoModel>> buscarProdutoPorId(@PathVariable Long id){
        Optional<ProdutoModel> request = produtoService.buscarProdutoPorId(id);
        return ResponseEntity.ok().body(request);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProdutoModel> atualizarProduto(@PathVariable Long id, @RequestBody ProdutoModel produto){
        ProdutoModel request = produtoService.atualizarProduto(id, produto);
        return ResponseEntity.ok().body(request);
    }

}
