package com.example.atividade22042026.service;

import com.example.atividade22042026.model.FuncionarioModel;
import com.example.atividade22042026.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FuncionarioServices {

    @Autowired
    private FuncionarioRepository repository;

    public List<FuncionarioModel>ListarFuncionarios(){
        return repository.findAll();
    }

    public FuncionarioModel adcionarFuncionario(FuncionarioModel funcionarioModel){
        if (repository.findByEmail(funcionarioModel.getEmail()).isPresent()){
            throw new RuntimeException(("Já existe um funcionário cadastrado"));
        }
        return repository.save(funcionarioModel);
    }


    public FuncionarioModel atualizarFuncionario(Long id, FuncionarioModel funcionarioModel){
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Funcionário não encontrado");
        }
        funcionarioModel.setId(id);
        return repository.save(funcionarioModel);
    }



    public void excluir (Long id){
        if (!repository.existsById(id)){
            throw new IllegalArgumentException("Funcionario não encontrado");
        }
        repository.deleteById(id);
    }


}
