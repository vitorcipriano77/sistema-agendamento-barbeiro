package com.cipriano.agendamento.services;

import com.cipriano.agendamento.infrastructure.entity.Agendamento;
import com.cipriano.agendamento.repository.AgendamentoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AgendamentoService {

    private final AgendamentoRepository repository;

    public AgendamentoService(AgendamentoRepository repository) {
        this.repository = repository;
    }

    public Agendamento criarAgendamento(Agendamento agendamento) {

        LocalDateTime inicio = agendamento.getDataHoraAgendamento();
        LocalDateTime fim = inicio.plusHours(1); // duração fixa de 1 hora

        boolean conflito = repository.existsByBarbeiroAndDataHoraAgendamentoBetween(
                agendamento.getBarbeiro(),
                inicio,
                fim
        );

        if (conflito) {
            throw new RuntimeException("O horário já está ocupado para esse barbeiro.");
        }

        return repository.save(agendamento);
    }
}