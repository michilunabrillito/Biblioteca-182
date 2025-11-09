package com.example.modelo;


public class bibliotecarioVO {
    int IdBibliotecario;
    String nombre;
    String apellido;
    int dni;
    String email;
    int NroEmpleado;
    char turno;


    public bibliotecarioVO() {
    }


    public bibliotecarioVO(int idBibliotecario, String nombre, String apellido, int dni, String email, int nroEmpleado,
            char turno) {
        IdBibliotecario = idBibliotecario;
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.email = email;
        NroEmpleado = nroEmpleado;
        this.turno = turno;
    }


    public int getIdBibliotecario() {
        return IdBibliotecario;
    }


    public void setIdBibliotecario(int idBibliotecario) {
        IdBibliotecario = idBibliotecario;
    }


    public String getNombre() {
        return nombre;
    }


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


    public String getApellido() {
        return apellido;
    }


    public void setApellido(String apellido) {
        this.apellido = apellido;
    }


    public int getDni() {
        return dni;
    }


    public void setDni(int dni) {
        this.dni = dni;
    }


    public String getEmail() {
        return email;
    }


    public void setEmail(String email) {
        this.email = email;
    }


    public int getNroEmpleado() {
        return NroEmpleado;
    }


    public void setNroEmpleado(int nroEmpleado) {
        NroEmpleado = nroEmpleado;
    }


    public char getTurno() {
        return turno;
    }


    public void setTurno(char turno) {
        this.turno = turno;
    }


    @Override
    public String toString() {
        return "bibliotecarioVO [IdBibliotecario=" + IdBibliotecario + ", nombre=" + nombre + ", apellido=" + apellido
                + ", dni=" + dni + ", email=" + email + ", NroEmpleado=" + NroEmpleado + ", turno=" + turno + "]";
    }


    
    


    

}