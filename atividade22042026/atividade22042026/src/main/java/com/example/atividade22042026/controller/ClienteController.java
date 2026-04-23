package com.example.atividade22042026.controller;

import com.example.atividade22042026.model.ClienteModel;
import com.example.atividade22042026.service.ClienteServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping ("/clientes")
public class ClienteController {
    @Autowired
    private ClienteServices services;

    @GetMapping
    public List<ClienteModel>ListarCliente(){
        return services.ListarCliente();
    }

    @PostMapping
    public ResponseEntity<Map<String, String>>AdicionarCliente(@RequestBody ClienteModel clienteModel){
        services.adcionarCliente(clienteModel);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Map.of("Mensagem","Cliente cadastrado com sucesso"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>>atualizarCliente(
            @PathVariable Long id,
            @RequestBody ClienteModel clienteModel){
        services.atualizarCliente(id, clienteModel);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Map.of("Mensagem","Cliente atualizado com sucesso"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>>deletarCliente(@PathVariable Long id){
        services.excluir(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Map.of("Mensagem ","Cliente excluido com sucesso"));
    }

}
