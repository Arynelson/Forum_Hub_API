package com.forumhub.api.domain.topico;

import java.time.LocalDateTime;

public record DadosDetalhamentoTopico(
        Long id,
        String titulo,
        String mensagem,
        LocalDateTime dataCriacao,
        StatusTopico status,
        Long idAutor,
        Long idCurso
) {
    // Construtor adicional para facilitar a conversão da Entidade para o DTO
    public DadosDetalhamentoTopico(Topico topico) {
        this(
            topico.getId(),
            topico.getTitulo(),
            topico.getMensagem(),
            topico.getDataCriacao(),
            topico.getStatus(),
            topico.getAutor().getId(),
            topico.getCurso().getId()
        );
    }
}
