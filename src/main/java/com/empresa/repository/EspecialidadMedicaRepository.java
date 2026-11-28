package com.empresa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.empresa.entity.EspecialidadMedica;

public interface EspecialidadMedicaRepository
        extends JpaRepository<EspecialidadMedica, Integer> {

    public interface ConsultaFila {
        Integer getIdEspecialidad();
        String getDoctor();
        String getEspecialidad();
        String getColegiatura();
        String getEstado();
    }

    public interface ReporteFila {
        String getNombre();
        Long getCantidad();
    }

    // Consulta por doctor y tipo de especialidad

    @Query("""
        SELECT e.idEspecialidad AS idEspecialidad,
               CONCAT(CONCAT(d.nombres, ' '), d.apellidos) AS doctor,
               t.descripcion AS especialidad,
               e.colegiatura AS colegiatura,
               e.estado AS estado
        FROM EspecialidadMedica e
        JOIN e.doctor d
        JOIN e.especialidadTipo t
        WHERE (:idDoctor = 0 OR d.idUsuario = :idDoctor)
        AND (:idTipo = 0 OR t.idDataCatalogo = :idTipo)
        """)
    List<ConsultaFila> consultar(
        @Param("idDoctor") Integer idDoctor,
        @Param("idTipo") Integer idTipo
    );

    // Reporte por tipo de especialidad

    @Query("""
        SELECT t.descripcion AS nombre,
               COUNT(e) AS cantidad
        FROM EspecialidadMedica e
        JOIN e.especialidadTipo t
        GROUP BY t.idDataCatalogo, t.descripcion
        """)
    List<ReporteFila> reportePorEspecialidad();

    // Reporte por estado

    @Query("""
        SELECT e.estado AS nombre,
               COUNT(e) AS cantidad
        FROM EspecialidadMedica e
        GROUP BY e.estado
        """)
    List<ReporteFila> reportePorEstado();

}