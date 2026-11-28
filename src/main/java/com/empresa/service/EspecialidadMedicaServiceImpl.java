package com.empresa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.empresa.entity.EspecialidadMedica;
import com.empresa.repository.EspecialidadMedicaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EspecialidadMedicaServiceImpl implements EspecialidadMedicaService {

    private final EspecialidadMedicaRepository repository;

    @Override
    public List<EspecialidadMedica> listarTodos() {
        return repository.findAll();
    }

    @Override
    public Optional<EspecialidadMedica> obtenerPorId(Integer id) {
        return repository.findById(id);
    }

    @Override
    public EspecialidadMedica registrar(EspecialidadMedica obj) {
        return repository.save(obj);
    }

    @Override
    public EspecialidadMedica actualizar(EspecialidadMedica obj) {
        return repository.save(obj);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }

    // Consulta por dos campos
    @Override
    public List<EspecialidadMedicaRepository.ConsultaFila> consultar(
            Integer idDoctor, Integer idTipo) {
        return repository.consultar(idDoctor, idTipo);
    }

    // Reporte por tipo de especialidad
    @Override
    public List<EspecialidadMedicaRepository.ReporteFila> reportePorEspecialidad() {
        return repository.reportePorEspecialidad();
    }

    // Reporte por estado
    @Override
    public List<EspecialidadMedicaRepository.ReporteFila> reportePorEstado() {
        return repository.reportePorEstado();
    }
}