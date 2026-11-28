package com.empresa.controller;

import java.util.Comparator;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.empresa.dto.UsuarioResponseDto;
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

	// ---------------------------------------------------------------
	// Combos de claves foraneas hacia usuario / cita_medica
	// ---------------------------------------------------------------

	// AtencionMedica (idCita)
	@GetMapping("/listaCitas")
	@ResponseBody
	public List<CitaMedica> listaCitas() {
		return citaMedicaService.listarTodos();
	}

	// CitaMedica (idDoctor), EspecialidadMedica (idDoctor), HorarioMedico (idDoctor)
	@GetMapping("/listaDoctores")
	@ResponseBody
	public List<UsuarioResponseDto> listaDoctores() {
		return usuarioService.listaPorRol(AppSettings.ROL_DOCTOR);
	}

	// CitaMedica (idPaciente), HistoriaClinica (idPaciente)
	@GetMapping("/listaPacientes")
	@ResponseBody
	public List<UsuarioResponseDto> listaPacientes() {
		return usuarioService.listaPorRol(AppSettings.ROL_PACIENTE);
	}

	// ---------------------------------------------------------------
	// Combos de claves foraneas hacia datacatalogo
	// ---------------------------------------------------------------

	// EspecialidadMedica (idEspecialidadTipo)
	@GetMapping("/listaEspecialidadMedica")
	@ResponseBody
	public List<DataCatalogo> listaEspecialidadMedica() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_01_ESPECIALIDAD_MEDICA);
	}

	// CitaMedica (idTipoCita)
	@GetMapping("/listaTipoDeCita")
	@ResponseBody
	public List<DataCatalogo> listaTipoDeCita() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_02_TIPO_DE_CITA);
	}

	// CitaMedica (idEstadoCita)
	@GetMapping("/listaEstadoDeCita")
	@ResponseBody
	public List<DataCatalogo> listaEstadoDeCita() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_03_ESTADO_DE_CITA);
	}

	// AtencionMedica (idTipoDiagnostico)
	@GetMapping("/listaTipoDeDiagnostico")
	@ResponseBody
	public List<DataCatalogo> listaTipoDeDiagnostico() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_04_TIPO_DE_DIAGNOSTICO);
	}

	// Pertenece a DetalleReceta (no se usa en los cinco registros de los alumnos)
	@GetMapping("/listaViaDeAdministracion")
	@ResponseBody
	public List<DataCatalogo> listaViaDeAdministracion() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_05_VIA_DE_ADMINISTRACION);
	}

	// HistoriaClinica (idGrupoSanguineo)
	@GetMapping("/listaGrupoSanguineo")
	@ResponseBody
	public List<DataCatalogo> listaGrupoSanguineo() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_06_GRUPO_SANGUINEO);
	}

	// HorarioMedico (idDiaSemana): ordenado de Lunes a Domingo (por id, no alfabetico)
	@GetMapping("/listaDiaDeLaSemana")
	@ResponseBody
	public List<DataCatalogo> listaDiaDeLaSemana() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_07_DIA_DE_LA_SEMANA)
				.stream()
				.sorted(Comparator.comparing(DataCatalogo::getIdDataCatalogo))
				.toList();
	}
}