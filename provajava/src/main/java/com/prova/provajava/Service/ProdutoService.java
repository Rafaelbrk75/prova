package com.prova.provajava.Service;

import com.prova.provajava.Model.ProdutoModel;
import com.prova.provajava.Repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {
    @Autowired
    private ProdutoRepository produtoRepository;

    public ProdutoModel criarProduto(ProdutoModel produto){
        return produtoRepository.save(produto);
    }

    public List<ProdutoModel> listarTodosOsProdutos(){
        return produtoRepository.findAll();
    }

    public Optional<ProdutoModel> buscarProdutoPorId(Long id){
        return produtoRepository.findById(id);
    }

    public ProdutoModel atualizarProduto(Long id, ProdutoModel produto){
        Optional<ProdutoModel> produtoAtualizado = buscarProdutoPorId(id);
        produtoAtualizado.get().setNome(produto.getNome());
        produtoAtualizado.get().setDescricao(produto.getDescricao());
        produtoAtualizado.get().setPreco(produto.getPreco());
        produtoAtualizado.get().setStatus(produto.getStatus());

        return produtoRepository.save(produto);
    }

    public void deletarProduto(Long id){
        produtoRepository.deleteById(id);
    }
}
