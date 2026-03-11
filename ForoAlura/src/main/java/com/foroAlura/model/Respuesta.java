package com.foroAlura.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "respuestas")
public class Respuesta {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, columnDefinition = "TEXT")
	private String mensaje;

	@Column(nullable = false)
	private LocalDateTime fechaCreacion;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "autor_id", nullable = false)
	private Usuario autor;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "topico_id", nullable = false)
	private Topico topico;

	public Respuesta() {}

	public Respuesta(String mensaje, Usuario autor, Topico topico) {
		this.mensaje = mensaje;
		this.autor = autor;
		this.topico = topico;
		this.fechaCreacion = LocalDateTime.now();
	}

	public Long getId() { return id; }
	public String getMensaje() { return mensaje; }
	public LocalDateTime getFechaCreacion() { return fechaCreacion; }
	public Usuario getAutor() { return autor; }
	public Topico getTopico() { return topico; }

}
