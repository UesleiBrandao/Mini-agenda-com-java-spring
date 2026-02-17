package com.uesleibrandao.agenda_com_java_spring.service;

import com.uesleibrandao.agenda_com_java_spring.dto.AgendamentoCreateRequest;
import com.uesleibrandao.agenda_com_java_spring.dto.AgendamentoResponse;
import com.uesleibrandao.agenda_com_java_spring.dto.AgendamentoUpdateRequest;
import com.uesleibrandao.agenda_com_java_spring.entity.Agendamento;
import com.uesleibrandao.agenda_com_java_spring.entity.StatusAgendamento;
import com.uesleibrandao.agenda_com_java_spring.mapper.AgendamentoMapper;
import com.uesleibrandao.agenda_com_java_spring.repository.AgendamentoRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class AgendamentoService {


    private final AgendamentoRepository repository;

    public AgendamentoService(AgendamentoRepository repository){
        this.repository = repository;
    }
    @Transactional
    public AgendamentoResponse criar(@Valid AgendamentoCreateRequest req){
        validarIntervalo(req.data_inicio(), req.data_fim());
        checkConflito(req.usuario(), req.data_inicio(), req.data_fim(), null);
        Agendamento entity = AgendamentoMapper.toEntity(req);
        entity = repository.save(entity);
        return AgendamentoMapper.toResponse(entity);
    }
    @Transactional
    public AgendamentoResponse atualizar(Long id, @Valid AgendamentoUpdateRequest req){
        Agendamento entity = repository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Agendamento não encontrado"));
        AgendamentoMapper.merge(entity, req);
        validarIntervalo(req.data_inicio(), req.data_fim());
        checkConflito(entity.getUsuario(), req.data_inicio(), req.data_fim(), entity.getId());
        entity = repository.save(entity);
        return AgendamentoMapper.toResponse(entity);
    }

    //Buscar por id
    public AgendamentoResponse buscarPorId(Long id){
        Agendamento a = repository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Agendamento não encontrado"));
        return AgendamentoMapper.toResponse(a);
    }

    //Criando o Cancelar
    @Transactional
    public AgendamentoResponse cancelar(Long id){
        Agendamento entity = repository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Agendamento não encontrado"));
        entity.setStatus(StatusAgendamento.CANCELADO);
        entity = repository.save(entity);
        return AgendamentoMapper.toResponse(entity);
    }
// Criaçao do concluido
    public AgendamentoResponse concluir(Long id){
        Agendamento entity = repository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Agendamento não encontrado"));
        entity.setStatus(StatusAgendamento.CONCLUIDO);
        entity = repository.save(entity);
        return AgendamentoMapper.toResponse(entity);
    }

    private void validarIntervalo(LocalDateTime inicio, LocalDateTime fim){
        if(inicio == null || fim == null || !inicio.isBefore(fim)){
            throw new IllegalArgumentException("Intervalo inválido: Data de inicio deve ser anterior a data fim");
        }


    }


    private void checkConflito(String usuario, LocalDateTime inicio, LocalDateTime fim, Long id){
        if(repository.existsConflito(usuario,inicio,fim,id)){
            throw new IllegalArgumentException("Conflito na agenda: já existe outro horario n agenda.");
        }
    }

}
