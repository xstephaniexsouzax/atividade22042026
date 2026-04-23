package com.example.atividade22042026.service;

import com.example.atividade22042026.model.ClienteModel;
import com.example.atividade22042026.model.EntregadorModel;
import com.example.atividade22042026.model.ProdutoModel;
import com.example.atividade22042026.repository.EntregadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EntregadorService {
    @Autowired
    private EntregadorRepository repository;

    public List<EntregadorModel>ListarEntregador(){
        return repository.findAll();
    }

    public EntregadorModel adicionarEntregador(EntregadorModel entregadorModel){
        if ((repository.findByEmail(entregadorModel.getEmail())).isPresent()){
            throw new RuntimeException(("Já existe um entregador cadastrado"));
        }
        return repository.save(entregadorModel);
    }

    public EntregadorModel atualizarEntregador(Long id, EntregadorModel entregadorModel){
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Entregador não encontrado");
        }
        entregadorModel.setId(id);
        return repository.save(entregadorModel);
    }

    public void excluir (Long id){
        if ((!repository.existsById(id))){
            throw new IllegalArgumentException("Entregador não encontrado");
        }
        repository.deleteById(id);
    }

}
