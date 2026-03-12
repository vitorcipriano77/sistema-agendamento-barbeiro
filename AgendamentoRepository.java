package com.cipriano.agendamento.repository;

import com.cipriano.agendamento.infrastructure.entity.Agendamento;
import com.cipriano.agendamento.infrastructure.entity.Barbeiro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {

    // Verifica se já existe agendamento no horário exato
    boolean existsByBarbeiroAndDataHoraAgendamento(Barbeiro barbeiro, LocalDateTime dataHoraAgendamento);

    // Verifica se já existe agendamento dentro de intervalo de 1 hora
    boolean existsByBarbeiroAndDataHoraAgendamentoBetween(Barbeiro barbeiro, LocalDateTime inicio, LocalDateTime fim);
}