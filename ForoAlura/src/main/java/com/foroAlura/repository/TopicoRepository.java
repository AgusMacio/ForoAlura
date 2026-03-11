package com.foroAlura.repository;

import com.foroAlura.model.Topico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TopicoRepository extends JpaRepository<Topico, Long> {
	boolean existsByTituloAndMensaje(String titulo, String mensaje);
	Optional<Topico> findByIdAndAutorId(Long id, Long autorId);
}
