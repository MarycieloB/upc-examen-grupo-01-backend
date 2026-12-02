package com.empresa.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.empresa.dto.ConsultaCitaMedicaDto;
import com.empresa.dto.ReporteCitaMedicaDto;
import com.empresa.entity.CitaMedica;
import com.empresa.service.CitaMedicaService;
import com.empresa.util.AppSettings;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/citaMedica")
@CrossOrigin(origins = {
    AppSettings.URL_CROSS_ORIGIN,
    AppSettings.URL_CROSS_ORIGIN_RENDER
})
@RequiredArgsConstructor
public class CitaMedicaController {

    private final CitaMedicaService service;

    @GetMapping
    public ResponseEntity<List<CitaMedica>> listar() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CitaMedica> obtenerPorId(
            @PathVariable Integer id) {

        return service.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<CitaMedica> registrar(
            @RequestBody CitaMedica obj) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.registrar(obj));
    }

    @PutMapping
    public ResponseEntity<CitaMedica> actualizar(
            @RequestBody CitaMedica obj) {

        return ResponseEntity.ok(service.actualizar(obj));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable Integer id) {

        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // CONSULTA POR DOCTOR Y FECHA

    @GetMapping("/consulta")
    public ResponseEntity<List<ConsultaCitaMedicaDto>> consultar(

            @RequestParam(name = "idDoctor", required = false)
            Integer idDoctor,

            @RequestParam(name = "fechaCita", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate fechaCita) {

        return ResponseEntity.ok(
                service.consultar(idDoctor, fechaCita));
    }

    // REPORTE 1: CITAS POR TIPO

    @GetMapping("/reportePorTipoCita")
    public ResponseEntity<List<ReporteCitaMedicaDto>>
            reportePorTipoCita() {

        return ResponseEntity.ok(
                service.reportePorTipoCita());
    }

    // REPORTE 2: CITAS POR ESTADO

    @GetMapping("/reportePorEstadoCita")
    public ResponseEntity<List<ReporteCitaMedicaDto>>
            reportePorEstadoCita() {

        return ResponseEntity.ok(
                service.reportePorEstadoCita());
    }
}