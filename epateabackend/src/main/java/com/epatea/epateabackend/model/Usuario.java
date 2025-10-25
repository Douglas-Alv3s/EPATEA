package com.epatea.epateabackend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data; 

@Entity
@Data 
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    
    @Column(unique = true)
    private String email; // Usado para login
    
    private String senha; // Armazenamento simples, **sem hash - Momentaneamente** para simplificar o UC01 

    @Enumerated(EnumType.STRING)
    private Permissao permissao;
    
    // Enum para as permissões
    public enum Permissao {
        ALUNO,
        PROFESSOR
    }
}