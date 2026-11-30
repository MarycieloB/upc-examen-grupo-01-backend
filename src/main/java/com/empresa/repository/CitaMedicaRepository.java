
package com.empresa.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.empresa.entity.CitaMedica;
import com.empresa.entity.Usuario;

public interface CitaMedicaRepository 
        extends JpaRepository<CitaMedica, Integer> {

    // Consultar citas por doctor
    List<CitaMedica> findByDoctor(Usuario doctor);

    // Consultar citas por fecha
    List<CitaMedica> findByFechaCita(LocalDate fechaCita);

    // Consultar citas por doctor y fecha
    List<CitaMedica> findByDoctorAndFechaCita(
            Usuario doctor, LocalDate fechaCita);

    // Reporte 1: cantidad de citas por tipo
    @Query("""
            SELECT c.tipoCita, COUNT(c)
            FROM CitaMedica c
            GROUP BY c.tipoCita
            """)
    List<Object[]> reportePorTipoCita();

    // Reporte 2: cantidad de citas por estado
    @Query("""
            SELECT c.estadoCita, COUNT(c)
            FROM CitaMedica c
            GROUP BY c.estadoCita
            """)
    List<Object[]> reportePorEstadoCita();
}
