package com.example.atividade22042026.repository;

import com.example.atividade22042026.model.EntregadorModel;
import com.example.atividade22042026.model.ProdutoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EntregadorRepository extends JpaRepository<EntregadorModel, Long> {
    Optional<EntregadorModel> findByEmail(String email);
}
