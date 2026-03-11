package com.foroAlura.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "topicos")
public class Topico {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String titulo;

	@Column(nullable = false, columnDefinition = "TEXT")
	private String mensaje;

	@Column(nullable = false)
	private LocalDateTime fechaCreacion;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private EstadoTopico estado;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "autor_id", nullable = false)
	private Usuario autor;

	@Column(nullable = false)
	private String curso;

	@OneToMany(mappedBy = "topico", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Respuesta> respuestas = new ArrayList<>();

	public Topico() {}

	public Topico(String titulo, String mensaje, Usuario autor, String curso) {
		this.titulo = titulo;
		this.mensaje = mensaje;
		this.autor = autor;
		this.curso = curso;
		this.estado = EstadoTopico.ABIERTO;
		this.fechaCreacion = LocalDateTime.now();
	}

	public Long getId() { return id; }
	public String getTitulo() { return titulo; }
	public String getMensaje() { return mensaje; }
	public LocalDateTime getFechaCreacion() { return fechaCreacion; }
	public EstadoTopico getEstado() { return estado; }
	public Usuario getAutor() { return autor; }
	public String getCurso() { return curso; }
	public List<Respuesta> getRespuestas() { return respuestas; }

	public void setTitulo(String titulo) { this.titulo = titulo; }
	public void setMensaje(String mensaje) { this.mensaje = mensaje; }
	public void setEstado(EstadoTopico estado) { this.estado = estado; }
	public void setCurso(String curso) { this.curso = curso; }

}
