
package com.empresa.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.empresa.dto.ConsultaCitaMedicaDto;
import com.empresa.dto.ReporteCitaMedicaDto;
import com.empresa.entity.CitaMedica;
import com.empresa.entity.Usuario;
import com.empresa.entity.DataCatalogo;
import com.empresa.repository.CitaMedicaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CitaMedicaServiceImpl implements CitaMedicaService {

    private final CitaMedicaRepository repository;

    @Override
    public List<CitaMedica> listarTodos() {
        return repository.findAll();
    }

    @Override
    public Optional<CitaMedica> obtenerPorId(Integer id) {
        return repository.findById(id);
    }

    @Override
    public CitaMedica registrar(CitaMedica obj) {
        return repository.save(obj);
    }

    @Override
    public CitaMedica actualizar(CitaMedica obj) {
        return repository.save(obj);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }

    // CONSULTA POR DOCTOR Y FECHA

    @Override
    @Transactional(readOnly = true)
    public List<ConsultaCitaMedicaDto> consultar(
            Integer idDoctor, LocalDate fechaCita) {

        List<CitaMedica> citas;

        if (idDoctor != null && fechaCita != null) {

            Usuario doctor = new Usuario();
            doctor.setIdUsuario(idDoctor);

            citas = repository.findByDoctorAndFechaCita(
                    doctor, fechaCita);

        } else if (idDoctor != null) {

            Usuario doctor = new Usuario();
            doctor.setIdUsuario(idDoctor);

            citas = repository.findByDoctor(doctor);

        } else if (fechaCita != null) {

            citas = repository.findByFechaCita(fechaCita);

        } else {

            citas = repository.findAll();
        }

        return citas.stream()
                .map(c -> new ConsultaCitaMedicaDto(
                        c.getIdCita(),
                        c.getPaciente().getNombreCompleto(),
                        c.getDoctor().getNombreCompleto(),
                        c.getTipoCita().getDescripcion(),
                        c.getEstadoCita().getDescripcion(),
                        c.getFechaCita(),
                        c.getHoraCita(),
                        c.getMotivoConsulta(),
                        c.getEstado()
                ))
                .toList();
    }

    // REPORTE 1: CITAS POR TIPO

    @Override
    @Transactional(readOnly = true)
    public List<ReporteCitaMedicaDto> reportePorTipoCita() {

        return repository.reportePorTipoCita()
                .stream()
                .map(fila -> new ReporteCitaMedicaDto(
                        ((DataCatalogo) fila[0]).getDescripcion(),
                        ((Number) fila[1]).longValue()
                ))
                .toList();
    }

    // REPORTE 2: CITAS POR ESTADO

    @Override
    @Transactional(readOnly = true)
    public List<ReporteCitaMedicaDto> reportePorEstadoCita() {

        return repository.reportePorEstadoCita()
                .stream()
                .map(fila -> new ReporteCitaMedicaDto(
                        ((DataCatalogo) fila[0]).getDescripcion(),
                        ((Number) fila[1]).longValue()
                ))
                .toList();
    }
}
