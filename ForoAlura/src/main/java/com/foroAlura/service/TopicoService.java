package com.foroAlura.service;

import com.foroAlura.dto.request.CreateTopicoRequest;
import com.foroAlura.dto.request.UpdateTopicoRequest;
import com.foroAlura.dto.response.TopicoDetailResponse;
import com.foroAlura.dto.response.TopicoSummaryResponse;
import com.foroAlura.exception.DuplicateResourceException;
import com.foroAlura.exception.ForbiddenException;
import com.foroAlura.exception.ResourceNotFoundException;
import com.foroAlura.model.Topico;
import com.foroAlura.model.Usuario;
import com.foroAlura.repository.TopicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TopicoService {

	@Autowired
	private TopicoRepository topicoRepository;

	@Transactional
	public TopicoDetailResponse crear(CreateTopicoRequest request, Usuario autor) {
		if (topicoRepository.existsByTituloAndMensaje(request.titulo(), request.mensaje())) {
			throw new DuplicateResourceException("Ya existe un tópico con ese título y mensaje.");
		}
		Topico topico = new Topico(request.titulo(), request.mensaje(), autor, request.curso());
		return new TopicoDetailResponse(topicoRepository.save(topico));
	}

	@Transactional(readOnly = true)
	public Page<TopicoSummaryResponse> listar(Pageable pageable) {
		return topicoRepository.findAll(pageable).map(TopicoSummaryResponse::new);
	}

	@Transactional(readOnly = true)
	public TopicoDetailResponse buscarPorId(Long id) {
		return topicoRepository.findById(id)
				.map(TopicoDetailResponse::new)
				.orElseThrow(() -> new ResourceNotFoundException("Tópico no encontrado: " + id));
	}

	@Transactional
	public TopicoDetailResponse actualizar(Long id, UpdateTopicoRequest request, Usuario autor) {
		Topico topico = topicoRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Tópico no encontrado: " + id));

		if (!topico.getAutor().getId().equals(autor.getId())) {
			throw new ForbiddenException("Solo el autor puede modificar este tópico.");
		}

		if (request.titulo() != null) topico.setTitulo(request.titulo());
		if (request.mensaje() != null) topico.setMensaje(request.mensaje());
		if (request.curso() != null) topico.setCurso(request.curso());
		if (request.estado() != null) topico.setEstado(request.estado());

		return new TopicoDetailResponse(topicoRepository.save(topico));
	}

	@Transactional
	public void eliminar(Long id, Usuario autor) {
		Topico topico = topicoRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Tópico no encontrado: " + id));

		if (!topico.getAutor().getId().equals(autor.getId())) {
			throw new ForbiddenException("Solo el autor puede eliminar este tópico.");
		}

		topicoRepository.delete(topico);
	}

}
