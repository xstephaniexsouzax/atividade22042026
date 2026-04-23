package com.example.atividade22042026.controller;


import com.example.atividade22042026.model.FuncionarioModel;
import com.example.atividade22042026.service.FuncionarioServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/funcionarios")
public class FuncionarioController {

    @Autowired
    private FuncionarioServices services;

    @GetMapping
    public List<FuncionarioModel>ListarFuncionario(){
        return services.ListarFuncionarios();
    }

    @PostMapping
    public ResponseEntity<Map<String,String>>AdicionarFuncionario(@RequestBody FuncionarioModel funcionarioModel){
        services.adcionarFuncionario(funcionarioModel);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Map.of("Mensagem", "Funcionário cadastrado com sucesso"));

    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>>atualizarFuncionario(
            @PathVariable Long id,
            @RequestBody FuncionarioModel funcionarioModel) {
        services.atualizarFuncionario(id, funcionarioModel);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Map.of("Mensagem","Funcionario atualizado com sucesso"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String,String>>deletarFuncionario(@PathVariable Long id){

        services.excluir(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Map.of("Mensagem", "Funcionario excluido com sucesso"));
    }

}
