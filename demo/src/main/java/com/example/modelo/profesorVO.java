package com.example.modelo;


public class profesorVO extends personaVO{

    // Atributos específicos
    int idProfesore;
    private int nroLegajo;
    private String materia;
    private int año;
    private char turno;

    // Constructor vacío
    public profesorVO() {
        super(); // Llama al constructor vacío de persona
    }

    // Constructor con atributos propios
   
    // Getters
    public int getNroLegajo() {
        return nroLegajo;
    }

    public profesorVO(int idPersona, String nombre, String apellido, int dni, String email, int idProfesore,
            int nroLegajo, String materia, int año, char turno) {
        super(idPersona, nombre, apellido, dni, email);
        this.idProfesore = idProfesore;
        this.nroLegajo = nroLegajo;
        this.materia = materia;
        this.año = año;
        this.turno = turno;
    }

    

    public String getMateria() {
        return materia;
    }

    public int getAño() {
        return año;
    }

    public char getTurno() {
        return turno;
    }

    // Setters
    public void setNroLegajo(int nroLegajo) {
        this.nroLegajo = nroLegajo;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public void setTurno(char turno) {
        this.turno = turno;
    }

    public int getIdProfesore() {
        return idProfesore;
    }
    
    public void setIdProfesore(int idProfesore) {
        this.idProfesore = idProfesore;
    }

    // toString para impresión ordenada

       @Override
    public String toString() {
        return "profesoreVO [idProfesore=" + idProfesore + ", nroLegajo=" + nroLegajo + ", materia=" + materia
                + ", año=" + año + ", turno=" + turno + "]";
    }

       
}