package com.empresa.controller;

import java.util.Comparator;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.empresa.dto.UsuarioResponseDto;
import com.empresa.dto.EspecialidadTipoDto;
import com.empresa.entity.CitaMedica;
import com.empresa.entity.DataCatalogo;
import com.empresa.service.CitaMedicaService;
import com.empresa.service.DataCatalogoService;
import com.empresa.service.UsuarioService;
import com.empresa.util.AppSettings;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/util")
@CrossOrigin(origins = {
    AppSettings.URL_CROSS_ORIGIN,
    AppSettings.URL_CROSS_ORIGIN_RENDER
})
@RequiredArgsConstructor
public class UtilController {

    private final DataCatalogoService dataCatalogoService;
    private final CitaMedicaService citaMedicaService;
    private final UsuarioService usuarioService;

    @GetMapping("/listaCitas")
    @ResponseBody
    public List<CitaMedica> listaCitas() {
        return citaMedicaService.listarTodos();
    }

    @GetMapping("/listaDoctores")
    @ResponseBody
    public List<UsuarioResponseDto> listaDoctores() {
        return usuarioService.listaPorRol(
                AppSettings.ROL_DOCTOR);
    }

    @GetMapping("/listaPacientes")
    @ResponseBody
    public List<UsuarioResponseDto> listaPacientes() {
        return usuarioService.listaPorRol(
                AppSettings.ROL_PACIENTE);
    }

    // EspecialidadMedica (idEspecialidadTipo)
    @GetMapping("/listaEspecialidadMedica")
    @ResponseBody
    public List<EspecialidadTipoDto> listaEspecialidadMedica() {
        return dataCatalogoService
                .listaDataCatalogo(
                    AppSettings.CATALOGO_01_ESPECIALIDAD_MEDICA)
                .stream()
                .map(e -> new EspecialidadTipoDto(
                    e.getIdDataCatalogo(),
                    e.getDescripcion()
                ))
                .toList();
    }

    @GetMapping("/listaTipoDeCita")
    @ResponseBody
    public List<EspecialidadTipoDto> listaTipoDeCita() {
        return dataCatalogoService
                .listaDataCatalogo(
                    AppSettings.CATALOGO_02_TIPO_DE_CITA)
                .stream()
                .map(e -> new EspecialidadTipoDto(
                    e.getIdDataCatalogo(),
                    e.getDescripcion()
                ))
                .toList();
    }

    @GetMapping("/listaEstadoDeCita")
    @ResponseBody
    public List<EspecialidadTipoDto> listaEstadoDeCita() {
        return dataCatalogoService
                .listaDataCatalogo(
                    AppSettings.CATALOGO_03_ESTADO_DE_CITA)
                .stream()
                .map(e -> new EspecialidadTipoDto(
                    e.getIdDataCatalogo(),
                    e.getDescripcion()
                ))
                .toList();
    }

    @GetMapping("/listaTipoDeDiagnostico")
    @ResponseBody
    public List<DataCatalogo> listaTipoDeDiagnostico() {
        return dataCatalogoService.listaDataCatalogo(
                AppSettings.CATALOGO_04_TIPO_DE_DIAGNOSTICO);
    }

    @GetMapping("/listaViaDeAdministracion")
    @ResponseBody
    public List<DataCatalogo> listaViaDeAdministracion() {
        return dataCatalogoService.listaDataCatalogo(
                AppSettings.CATALOGO_05_VIA_DE_ADMINISTRACION);
    }

    @GetMapping("/listaGrupoSanguineo")
    @ResponseBody
    public List<DataCatalogo> listaGrupoSanguineo() {
        return dataCatalogoService.listaDataCatalogo(
                AppSettings.CATALOGO_06_GRUPO_SANGUINEO);
    }

    @GetMapping("/listaDiaDeLaSemana")
    @ResponseBody
    public List<DataCatalogo> listaDiaDeLaSemana() {
        return dataCatalogoService
                .listaDataCatalogo(
                    AppSettings.CATALOGO_07_DIA_DE_LA_SEMANA)
                .stream()
                .sorted(Comparator.comparing(
                    DataCatalogo::getIdDataCatalogo))
                .toList();
    }
}