package com.forumhub.api.domain.topico;

import java.time.LocalDateTime;

public record DadosListagemTopico(
        Long id,
        String titulo,
        String mensagem,
        LocalDateTime dataCriacao,
        StatusTopico status,
        String nomeAutor,
        String nomeCurso
) {
    // Construtor para facilitar a conversão da Entidade para o DTO
    public DadosListagemTopico(Topico topico) {
        this(
            topico.getId(),
            topico.getTitulo(),
            topico.getMensagem(),
            topico.getDataCriacao(),
            topico.getStatus(),
            topico.getAutor().getNome(), // Buscando o nome diretamente
            topico.getCurso().getNome()  // Buscando o nome diretamente
        );
    }
}
