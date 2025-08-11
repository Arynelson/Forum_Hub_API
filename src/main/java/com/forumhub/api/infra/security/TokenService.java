package com.forumhub.api.infra.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.forumhub.api.domain.usuario.Usuario;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.config.Elements;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class TokenService {

    @Value("${api.security.token.secret}")
    private String secret;

    public String gerarToken(Usuario usuario) {
        try {
            var algoritmo = Algorithm.HMAC256(secret);
            return JWT.create()
                    .withIssuer("API FórumHub") // Identifica quem emitiu o token
                    .withSubject(usuario.getEmail()) // Identifica o usuário (dono do token)
                    .withExpiresAt(dataExpiracao()) // Define o tempo de expiração
                    .sign(algoritmo); // Assina o token com o algoritmo e o segredo
        } catch (JWTCreationException exception){
            throw new RuntimeException("Erro ao gerar token JWT", exception);
        }
    }
    public String getSubject(String tokenJWT) {
        try {
            var algoritmo = Algorithm.HMAC256(secret);
            var verifier = JWT.require(algoritmo)
                    .withIssuer("API FórumHub") // O emissor DEVE ser idêntico ao da geração
                    .build();

            var decodedJWT = verifier.verify(tokenJWT);

            // --- DEBUG ---
            System.out.println("Token verificado com sucesso! Subject: " + decodedJWT.getSubject());
            // --- FIM DEBUG ---

            return decodedJWT.getSubject();
        } catch (JWTVerificationException exception) {
            // --- DEBUG ---
            System.err.println("Falha na verificação do JWT: " + exception.getMessage());
            // --- FIM DEBUG ---
            throw new RuntimeException("Token JWT inválido ou expirado!");
        }
    }


    private Instant dataExpiracao() {
        // Token válido por 2 horas a partir de agora
        return LocalDateTime.now().plusHours(2).toInstant(ZoneOffset.of("-03:00"));
    }
}
