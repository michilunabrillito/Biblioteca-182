package com.example.modelo;

import java.io.Serializable;

public class bibliografiaVO implements Serializable {
    int idBibliografia;
    private profesorVO profesor;
    private libroVO libro;

   public bibliografiaVO(){}
   
   public bibliografiaVO(int idBibliografia, profesorVO profesor, libroVO libro) {
       this.idBibliografia = idBibliografia;
       this.profesor = profesor;
       this.libro = libro; 
    }





    public profesorVO getProfesor() {
        return profesor;
    }

    public void setProfesor(profesorVO profesor) {
        this.profesor = profesor;
    }

    public libroVO getLibro() {
        return libro;
    }

    public void setLibro(libroVO libro) {
        this.libro = libro;
    }
    
    public int getIdBibliografia() {
        return idBibliografia;
    }

    public void setIdBibliografia(int idBibliografia) {
        this.idBibliografia = idBibliografia;
    }

    
    @Override
    public String toString() {
        return "bibliografiaVO [idBibliografia=" + idBibliografia + ", profesor=" + profesor + ", libro=" + libro + "]";
    }

  
}
