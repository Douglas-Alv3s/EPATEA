package com.epatea.epateabackend.service;

import com.epatea.epateabackend.dto.CadastroDTO;
import com.epatea.epateabackend.dto.LoginDTO;
import com.epatea.epateabackend.model.Usuario;
import com.epatea.epateabackend.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // Lógica de Cadastro
    public Usuario cadastrarUsuario(CadastroDTO cadastroDTO) {
        // Verifica se o email já existe
        if (usuarioRepository.findByEmail(cadastroDTO.getEmail()).isPresent()) {
            throw new RuntimeException("Email já cadastrado.");
        }

        Usuario novoUsuario = new Usuario();
        novoUsuario.setNome(cadastroDTO.getNome());
        novoUsuario.setEmail(cadastroDTO.getEmail());
        novoUsuario.setSenha(cadastroDTO.getSenha());
        novoUsuario.setPermissao(cadastroDTO.getPermissao());

        return usuarioRepository.save(novoUsuario);
    }

    // Lógica de Login (sem autenticação robusta/Spring Security)
    public Optional<Usuario> logarUsuario(LoginDTO loginDTO) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByEmail(loginDTO.getEmail());

        // Apenas verifica se o usuário existe e se a senha simples confere
        if (usuarioOpt.isPresent() && usuarioOpt.get().getSenha().equals(loginDTO.getSenha())) {
            return usuarioOpt;
        }
        
        return Optional.empty(); // Retorna vazio se falhar
    }
}
