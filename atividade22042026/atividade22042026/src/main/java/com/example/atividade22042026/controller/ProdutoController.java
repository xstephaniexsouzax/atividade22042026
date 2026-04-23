package com.example.atividade22042026.controller;

import com.example.atividade22042026.model.ProdutoModel;
import com.example.atividade22042026.service.ProdutoServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    @Autowired
    private ProdutoServices services;

    @GetMapping
    public List<ProdutoModel>listarProduto(){
        return services.ListarProdutos();
    }

    @PostMapping
    public ResponseEntity<Map<String,String>>adicionarProduto(@RequestBody ProdutoModel produtoModel){
        services.adicionarProduto(produtoModel);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Map.of("Mensagem", "Produto cadastrado com sucesso"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>>atualizarProduto(
            @PathVariable Long id,
            @RequestBody ProdutoModel produtoModel){
        services.atualizarProduto(id, produtoModel);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Map.of("Mensagem","Produto atualizado com sucesso"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String,String>>deletarProduto(@PathVariable Long id){
        services.excluir(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Map.of("Mensagem", "Produto excluido com sucesso"));
    }

}
