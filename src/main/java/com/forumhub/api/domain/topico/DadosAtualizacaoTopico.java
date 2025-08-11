package com.forumhub.api.domain.topico;

import jakarta.validation.constraints.NotNull;

// Usamos um record, mas os campos são opcionais. A validação no controller
// garantirá que pelo menos um campo seja enviado.
public record DadosAtualizacaoTopico(
        @NotNull // O ID é obrigatório para saber qual tópico atualizar
        Long id,
        String titulo,
        String mensagem,
        StatusTopico status
) {
}
