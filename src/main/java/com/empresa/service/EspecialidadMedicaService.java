package com.empresa.service;

import java.util.List;
import java.util.Optional;

import com.empresa.entity.EspecialidadMedica;
import com.empresa.repository.EspecialidadMedicaRepository;

public interface EspecialidadMedicaService {

    List<EspecialidadMedica> listarTodos();

    Optional<EspecialidadMedica> obtenerPorId(Integer id);

    EspecialidadMedica registrar(EspecialidadMedica obj);

    EspecialidadMedica actualizar(EspecialidadMedica obj);

    void eliminar(Integer id);

    List<EspecialidadMedicaRepository.ConsultaFila> consultar(
            Integer idDoctor, Integer idTipo);

    List<EspecialidadMedicaRepository.ReporteFila> reportePorEspecialidad();

    List<EspecialidadMedicaRepository.ReporteFila> reportePorEstado();

}