package com.example.modelo;

import java.io.Serializable;

public class libroVO implements Serializable {
    // Atributos
    private int idLibro;
    private String nombre;
    private String autor;
    private String editorial;
    private int isbn;
    private String genero;
    private boolean discontinuo;

    public libroVO() {
        // No hace nada, solo permite crear objetos sin valores.
        // crea un objeto vacio,que llama en Main
    }
    
        //costructor con parametro, va a formar parte la instanciacion de cada objeto.??
    public libroVO(int idLibro, String nombre, String autor, String editorial, int isbn, String genero, boolean discontinuo) {
        this.idLibro = idLibro;
        this.nombre = nombre;
        this.autor =  autor;
        this.editorial = editorial;
        this.isbn = isbn;
        this.genero = genero;
        this.discontinuo = discontinuo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) { //public quiere decir que se puede hacer uso, otra parte del codigo.
        this.nombre = nombre;              //private encambio quiere decir que solo se hace uso en esa parte del codigo.
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public int getIsbn() {
        return isbn;
    }

    public void setIsbn(int isbn) {
        this.isbn = isbn;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public boolean isDiscontinuo() {
        return discontinuo;
    }

    public void setDiscontinuo(boolean discontinuo) {
        this.discontinuo = discontinuo;
    }
    
    @Override
    public String toString() {
        return "librosVO [idLibro=" + idLibro + ", nombre=" + nombre + ", autor=" + autor + ", editorial=" + editorial
                + ", isbn=" + isbn + ", genero=" + genero + ", discontinuo=" + discontinuo + "]";
    }

    public int getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(int idLibro) {
        this.idLibro = idLibro;
    }

}
