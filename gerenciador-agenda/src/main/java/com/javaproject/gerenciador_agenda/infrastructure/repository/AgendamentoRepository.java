package com.javaproject.gerenciador_agenda.infrastructure.repository;

import com.javaproject.gerenciador_agenda.infrastructure.repository.entity.Agendamento;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {

    Agendamento findByServicoAndDataHoraAgendamentoBetween (
        String servico, LocalDateTime dataHoraInicio, LocalDateTime dataHoraFinal);
    
    @Transactional
    void deleteByDataHoraAgendamentoAndCliente(LocalDateTime dataHoraAgendamento, String cliente);

    List<Agendamento> findByDataHoraAgendamentoBetween(LocalDateTime dataHoraInicial, LocalDateTime dataHoraFinal);

    Agendamento findByDataHoraAgendamentoAndCliente(LocalDateTime dataHoraAgendamento, String cliente);
}