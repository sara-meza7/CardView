package com.example.cardview.clases;

public class Pelicula {
    private String titulo;
    private String genero1;
    private String genero2;
    private String imagen;

    public Pelicula(String titulo, String genero1, String genero2, String imagen) {
        this.titulo = titulo;
        this.genero1 = genero1;
        this.genero2 = genero2;
        this.imagen = imagen;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero1() {
        return genero1;
    }

    public void setGenero1(String genero1) {
        this.genero1 = genero1;
    }

    public String getGenero2() {
        return genero2;
    }

    public void setGenero2(String genero2) {
        this.genero2 = genero2;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }
}
