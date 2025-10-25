package com.epatea.epateabackend.controller;

import com.epatea.epateabackend.dto.CadastroDTO;
import com.epatea.epateabackend.dto.LoginDTO;
import com.epatea.epateabackend.model.Usuario;
import com.epatea.epateabackend.service.UsuarioService;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "http://localhost:3000") // Permite o acesso do Frontend em React (porta 3000)
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    // POST /api/usuarios/cadastro
    @PostMapping("/cadastro")
    public ResponseEntity<?> cadastrar(@RequestBody CadastroDTO cadastroDTO) {
        try {
            Usuario novoUsuario = usuarioService.cadastrarUsuario(cadastroDTO);
            // Retorna apenas dados essenciais após o cadastro
            return new ResponseEntity<>("Usuário " + novoUsuario.getNome() + " (" + novoUsuario.getPermissao() + ") cadastrado com sucesso!", HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // POST /api/usuarios/login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO loginDTO) {
        Optional<Usuario> usuarioOpt = usuarioService.logarUsuario(loginDTO);

        if (usuarioOpt.isPresent()) {
            Usuario usuarioLogado = usuarioOpt.get();
            // Retorna um DTO com dados de sessão simples
            return ResponseEntity.ok().body(new LoginResponseDTO(
                usuarioLogado.getId(),
                usuarioLogado.getNome(),
                usuarioLogado.getEmail(),
                usuarioLogado.getPermissao().name()
            ));
        } else {
            return new ResponseEntity<>("Email ou senha inválidos.", HttpStatus.UNAUTHORIZED);
        }
    }
    
    // DTO auxiliar para a resposta do Login
    // (Pode ser uma classe separada, mas simplificamos aqui)
    private record LoginResponseDTO(Long id, String nome, String email, String permissao) {}
}
