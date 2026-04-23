package com.example.atividade22042026.model;

import jakarta.persistence.*;

@Entity
@Table(name = "cliente_model")
public class ClienteModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private String nome;
    private String email;
    private String telefone;
    private String formaPagamento;
    private String endereco;

    
}
