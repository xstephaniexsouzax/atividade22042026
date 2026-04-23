package com.example.atividade22042026.controller;

import com.example.atividade22042026.model.EntregadorModel;
import com.example.atividade22042026.model.ProdutoModel;
import com.example.atividade22042026.service.EntregadorService;
import com.example.atividade22042026.service.ProdutoServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/entregadores")
public class EntregadorController {
    @Autowired
    private EntregadorService services;

    @GetMapping
    public List<EntregadorModel>listarEntregador(){
        return services.ListarEntregador();
    }

    @PostMapping
    public ResponseEntity<Map<String,String>> adicionarEntregador(@RequestBody EntregadorModel entregadorModel){
        services.adicionarEntregador(entregadorModel);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Map.of("Mensagem", "Entregador cadastrado com sucesso"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>>atualizarEntregador(
            @PathVariable Long id,
            @RequestBody EntregadorModel entregadorModel){
        services.atualizarEntregador(id, entregadorModel);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Map.of("Mensagem","Entregador atualizado com sucesso"));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String,String>>deletarEntregador(@PathVariable Long id){
        services.excluir(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Map.of("Mensagem", "Entregador excluido com sucesso"));
    }
}
