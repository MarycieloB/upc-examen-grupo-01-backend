
package com.empresa.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConsultaCitaMedicaDto {

    private Integer idCita;
    private String paciente;
    private String doctor;
    private String tipoCita;
    private String estadoCita;
    private LocalDate fechaCita;
    private LocalTime horaCita;
    private String motivoConsulta;
    private String estado;
}
