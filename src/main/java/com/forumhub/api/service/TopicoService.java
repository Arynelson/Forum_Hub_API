package com.forumhub.api.service;

import com.forumhub.api.domain.topico.DadosCadastroTopico;
import com.forumhub.api.domain.topico.Topico;
import com.forumhub.api.repository.CursoRepository;
import com.forumhub.api.repository.TopicoRepository;
import com.forumhub.api.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TopicoService {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CursoRepository cursoRepository;

    public Topico criarTopico(DadosCadastroTopico dados) {
        // 1. Valida se o autor e o curso existem
        var autor = usuarioRepository.findById(dados.idAutor())
                .orElseThrow(() -> new IllegalArgumentException("Autor não encontrado!"));

        var curso = cursoRepository.findById(dados.idCurso())
                .orElseThrow(() -> new IllegalArgumentException("Curso não encontrado!"));

        var topico = new Topico(dados, autor, curso);

        return topicoRepository.save(topico);
    }
}
