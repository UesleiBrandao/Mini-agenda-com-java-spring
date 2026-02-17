package com.uesleibrandao.agenda_com_java_spring.repository;

import com.uesleibrandao.agenda_com_java_spring.entity.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {

    @Query("""
        SELECT CASE WHEN COUNT(a) > 0 THEN true ELSE false END
            FROM Agendamento a
            WHERE a.usuario = :usuario
                AND a.status = com.uesleibrandao.agenda_com_java_spring.entity.StatusAgendamento.AGENDADO 
                AND (a.data_inicio < :fim AND a.data_fim > :inicio)
                AND(:ignoreId is NULL OR a.id <> :ignoreId)
    """)
    boolean existsConflito(@Param("usuario") String usuario,
                           @Param("inicio") LocalDateTime inicio,
                           @Param("fim") LocalDateTime fim,
                           @Param("ignoreId") Long ignoreId);
}
