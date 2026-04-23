package com.example.atividade22042026.repository;

import com.example.atividade22042026.model.FuncionarioModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FuncionarioRepository extends JpaRepository<FuncionarioModel, Long> {
    Optional<FuncionarioModel>findByEmail(String email);

}
