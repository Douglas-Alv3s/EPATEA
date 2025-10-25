package com.epatea.epateabackend.dto;

import com.epatea.epateabackend.model.Usuario;
import lombok.Data;

@Data
public class CadastroDTO {
    private String nome;
    private String email;
    private String senha;
    private Usuario.Permissao permissao; // ALUNO ou PROFESSOR
}
