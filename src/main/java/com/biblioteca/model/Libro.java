package com.biblioteca.model;

public class Libro {
    private Long id;
    private String titulo;
    private String autor;
    private String estado;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
