package com.forumhub.api.infra.security;

import com.forumhub.api.repository.UsuarioRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class SecurityFilter extends OncePerRequestFilter {

    @Autowired
    private TokenService tokenService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain )
            throws ServletException, IOException {

        var tokenJWT = recuperarToken(request);
        // --- DEBUG ---
        System.out.println("Token JWT recebido pelo filtro: " + tokenJWT);
        // --- FIM DEBUG ---

        if (tokenJWT != null) {
            // Se houver token, valida-o
            var subject = tokenService.getSubject(tokenJWT);
            var usuario = usuarioRepository.findByEmail(subject);
            // --- DEBUG ---
            System.out.println("Subject extraído: " + subject);
            if (usuario != null) {
                System.out.println("Usuário encontrado no banco: " + usuario.getUsername());
            } else {
                System.err.println("Usuário NÃO encontrado no banco para o subject: " + subject);
            }
            // --- FIM DEBUG ---
            // Informa ao Spring que o usuário está autenticado
            var authentication = new UsernamePasswordAuthenticationToken(usuario, null, usuario.getAuthorities());
            SecurityContextHolder.getContext().setAuthentication(authentication);

            // --- DEBUG ---
            System.out.println("Contexto de segurança definido para o usuário: " + SecurityContextHolder.getContext().getAuthentication().getName());
            // --- FIM DEBUG ---
        }

        // Continua o fluxo da requisição, permitindo que chegue ao controller
        filterChain.doFilter(request, response);
    }

    private String recuperarToken(HttpServletRequest request) {
        var authorizationHeader = request.getHeader("Authorization");
        // --- DEBUG ---
        System.out.println("Cabeçalho Authorization: " + authorizationHeader);
        // --- FIM DEBUG ---

        if (authorizationHeader != null) {
            // O token vem após o prefixo "Bearer "
            return authorizationHeader.replace("Bearer ", "");
        }
        return null;
    }
}
