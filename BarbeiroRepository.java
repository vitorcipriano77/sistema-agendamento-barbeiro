package com.cipriano.agendamento.repository;

import com.cipriano.agendamento.infrastructure.entity.Barbeiro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BarbeiroRepository extends JpaRepository<Barbeiro,Long> {
}