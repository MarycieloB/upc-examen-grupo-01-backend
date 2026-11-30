
package com.empresa.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.empresa.entity.CitaMedica;
import com.empresa.dto.ConsultaCitaMedicaDto;
import com.empresa.dto.ReporteCitaMedicaDto;

public interface CitaMedicaService {

    // Métodos existentes
    List<CitaMedica> listarTodos();

    Optional<CitaMedica> obtenerPorId(Integer id);

    CitaMedica registrar(CitaMedica obj);

    CitaMedica actualizar(CitaMedica obj);

    void eliminar(Integer id);

    // Consulta por doctor y fecha
    List<ConsultaCitaMedicaDto> consultar(
            Integer idDoctor, LocalDate fechaCita);

    // Reporte de citas por tipo
    List<ReporteCitaMedicaDto> reportePorTipoCita();

    // Reporte de citas por estado
    List<ReporteCitaMedicaDto> reportePorEstadoCita();
}
