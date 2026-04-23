package com.example.atividade22042026.service;

import com.example.atividade22042026.model.ProdutoModel;
import com.example.atividade22042026.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoServices {
    @Autowired
    private ProdutoRepository repository;

    public List<ProdutoModel>ListarProdutos(){
        return repository.findAll();
    }

    public ProdutoModel adicionarProduto(ProdutoModel produtoModel){
        if ((repository.findByLote(produtoModel.getLote())).isPresent()){
            throw new RuntimeException(("Já existe um produto cadastrado"));
        }
        return repository.save(produtoModel);
    }

    public ProdutoModel atualizarProduto(Long id, ProdutoModel produtoModel){
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Produto não encontrado");
        }
        produtoModel.setId(id);
        return repository.save(produtoModel);
    }


    public void excluir (Long id){
        if ((!repository.existsById(id))){
            throw new IllegalArgumentException("Produto não encontrado");
        }
        repository.deleteById(id);
    }
}
