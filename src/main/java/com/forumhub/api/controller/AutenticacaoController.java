package com.forumhub.api.controller;

import com.forumhub.api.domain.usuario.DadosAutenticacao;
import com.forumhub.api.domain.usuario.Usuario;
import com.forumhub.api.infra.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login" )
public class AutenticacaoController {

    @Autowired
    private AuthenticationManager manager;

    @Autowired
    private TokenService tokenService;

    // DTO para a resposta do token
    private record DadosTokenJWT(String token) {}

    @PostMapping
    public ResponseEntity efetuarLogin(@RequestBody @Valid DadosAutenticacao dados) {
        // 1. Cria um objeto de autenticação com os dados recebidos
        var authenticationToken = new UsernamePasswordAuthenticationToken(dados.email(), dados.senha());

        // 2. Dispara o processo de autenticação do Spring Security
        var authentication = manager.authenticate(authenticationToken);

        // 3. Se a autenticação for bem-sucedida, gera o token JWT
        var tokenJWT = tokenService.gerarToken((Usuario) authentication.getPrincipal());

        // 4. Retorna o token em uma resposta 200 OK
        return ResponseEntity.ok(new DadosTokenJWT(tokenJWT));
    }
}
