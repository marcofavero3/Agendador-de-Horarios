package com.devdog.agendador_horarios.services;

import com.devdog.agendador_horarios.infrastructure.entity.AgendamentoEntity;
import com.devdog.agendador_horarios.infrastructure.repository.AgendamentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;

    public AgendamentoEntity salvar(AgendamentoEntity agendamentoEntity){
        LocalDateTime dataHoraAgendamento = agendamentoEntity.getDataHoraAgendamento();
        LocalDateTime horaFim = agendamentoEntity.getDataHoraAgendamento().plusHours(1);

        List<AgendamentoEntity> agendados = agendamentoRepository.findByServicoAndDataHoraAgendamentoBetween(agendamentoEntity.getServico(), dataHoraAgendamento, horaFim);

        if(!agendados.isEmpty()){
            throw new RuntimeException("Já existe um agendamento para esse serviço nesse horário");
        }
        return agendamentoRepository.save(agendamentoEntity);
    }

    public void deletarAgendamento(LocalDateTime dataHoraAgendamento, String cliente){
        agendamentoRepository.deleteByDataHoraAgendamentoAndCliente(dataHoraAgendamento, cliente);
    }

    public List<AgendamentoEntity> buscarAgendamentosDia(LocalDateTime data){
        LocalDateTime primeiraHoraDia = data.toLocalDate().atStartOfDay();
        LocalDateTime horaFinalDia = data.toLocalDate().atTime(23, 59, 59);

        return agendamentoRepository.findByDataHoraAgendamentoBetween(primeiraHoraDia, horaFinalDia);
    }

    public AgendamentoEntity alterarAgendamento(AgendamentoEntity agendamentoEntity, String cliente, LocalDateTime dataHoraAgendamento){
        AgendamentoEntity agenda = agendamentoRepository.findByDataHoraAgendamentoAndCliente(dataHoraAgendamento, cliente);

        if(Objects.isNull(agenda)){
            throw new RuntimeException("Agendamento não está preenchido");
        }
        agendamentoEntity.setId(agenda.getId());
        return agendamentoRepository.save(agendamentoEntity);
    }


}
