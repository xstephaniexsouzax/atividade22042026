package com.example.atividade22042026.service;

import com.example.atividade22042026.model.ClienteModel;
import com.example.atividade22042026.repository.ClienteRepository;
import com.example.atividade22042026.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteServices {

    @Autowired
    private ClienteRepository repository;

    public List<ClienteModel>ListarCliente(){
        return repository.findAll();
    }

    public ClienteModel adcionarCliente(ClienteModel clienteModel){
        if ((repository.findByEmail(clienteModel.getEmail())).isPresent()){
            throw new RuntimeException("Já existe um cliente cadastrado");
        }
        return repository.save(clienteModel);
    }

    public ClienteModel atualizarCliente(Long id, ClienteModel clienteModel){
        if (!repository.existsById(id)){
            throw new IllegalArgumentException("Cliente atualizado com sucesso");
        }
        clienteModel.setId(id);
        return repository.save(clienteModel);
    }

    public void excluir (Long id){
        if (!repository.existsById(id)){
            throw new IllegalArgumentException("Cliente não encontrado");
        }
        repository.deleteById(id);
    }

}
