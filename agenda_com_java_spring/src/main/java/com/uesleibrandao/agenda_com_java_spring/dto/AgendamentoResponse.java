package com.uesleibrandao.agenda_com_java_spring.dto;

import com.uesleibrandao.agenda_com_java_spring.entity.StatusAgendamento;

import java.time.LocalDateTime;

public record AgendamentoResponse(
        Long id,
        String titulo,
        String descricao,
        LocalDateTime data_incio,
        LocalDateTime data_fim,
        StatusAgendamento status,
        String usuario,
        LocalDateTime criado_em,
        LocalDateTime atualizado_em
) {
}
