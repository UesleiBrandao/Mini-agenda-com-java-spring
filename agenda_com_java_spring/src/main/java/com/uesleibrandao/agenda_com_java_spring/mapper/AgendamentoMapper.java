package com.uesleibrandao.agenda_com_java_spring.mapper;

import com.uesleibrandao.agenda_com_java_spring.dto.AgendamentoCreateRequest;
import com.uesleibrandao.agenda_com_java_spring.dto.AgendamentoResponse;
import com.uesleibrandao.agenda_com_java_spring.dto.AgendamentoUpdateRequest;
import com.uesleibrandao.agenda_com_java_spring.entity.Agendamento;
import com.uesleibrandao.agenda_com_java_spring.entity.StatusAgendamento;

import java.time.LocalDateTime;

public class AgendamentoMapper {
    public  static Agendamento toEntity(AgendamentoCreateRequest req){
        return Agendamento.builder()
                .titulo(req.titulo())
                .descricao(req.descricao())
                .data_inicio(req.data_inicio())
                .data_fim(req.data_fim())
                .usuario(req.usuario())
                .status(StatusAgendamento.AGENDADO)
                .criado_em(LocalDateTime.now())
                .atualizado_em(LocalDateTime.now())
                .build();
    }

    public static  void merge(Agendamento entity, AgendamentoUpdateRequest req){
        if(req.titulo() != null){
            entity.setTitulo(req.titulo());
        }

        if(req.descricao() != null){
            entity.setDescricao(req.descricao());
        }

        if(req.data_inicio() != null){
            entity.setData_inicio(req.data_inicio());
        }

        if(req.data_fim() != null){
            entity.setData_fim(req.data_fim());
        }

    }
    public static AgendamentoResponse toResponse(Agendamento res){
        return  new AgendamentoResponse(
                res.getId(),
                res.getTitulo(),
                res.getDescricao(),
                res.getData_inicio(),
                res.getData_fim(),
                res.getStatus(),
                res.getUsuario(),
                res.getCriado_em(),
                res.getAtualizado_em()
        );
    }
}
