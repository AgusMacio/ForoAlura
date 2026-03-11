package com.foroAlura.controller;

import com.foroAlura.dto.request.CreateTopicoRequest;
import com.foroAlura.dto.request.UpdateTopicoRequest;
import com.foroAlura.dto.response.TopicoDetailResponse;
import com.foroAlura.dto.response.TopicoSummaryResponse;
import com.foroAlura.model.Usuario;
import com.foroAlura.service.TopicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

	@Autowired
	private TopicoService topicoService;

	@PostMapping
	public ResponseEntity<TopicoDetailResponse> crear(
			@RequestBody @Valid CreateTopicoRequest request,
			@AuthenticationPrincipal Usuario usuario,
			UriComponentsBuilder uriBuilder) {

		TopicoDetailResponse creado = topicoService.crear(request, usuario);
		var uri = uriBuilder.path("/topicos/{id}").buildAndExpand(creado.id()).toUri();
		return ResponseEntity.created(uri).body(creado);
	}

	@GetMapping
	public ResponseEntity<Page<TopicoSummaryResponse>> listar(
			@PageableDefault(size = 10, sort = "fechaCreacion", direction = Sort.Direction.DESC)
			Pageable pageable) {

		return ResponseEntity.ok(topicoService.listar(pageable));
	}

	@GetMapping("/{id}")
	public ResponseEntity<TopicoDetailResponse> buscarPorId(@PathVariable Long id) {
		return ResponseEntity.ok(topicoService.buscarPorId(id));
	}

	@PutMapping("/{id}")
	public ResponseEntity<TopicoDetailResponse> actualizar(
			@PathVariable Long id,
			@RequestBody UpdateTopicoRequest request,
			@AuthenticationPrincipal Usuario usuario) {

		return ResponseEntity.ok(topicoService.actualizar(id, request, usuario));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(
			@PathVariable Long id,
			@AuthenticationPrincipal Usuario usuario) {

		topicoService.eliminar(id, usuario);
		return ResponseEntity.noContent().build();
	}

}
