package com.example;

import com.example.controlador.ConectarBase;
import com.example.controlador.libroDAO;
import com.example.modelo.alumnoVO;
import com.example.modelo.bibliotecarioVO;
import com.example.modelo.libroVO;
import com.example.modelo.personaVO;
import com.example.modelo.prestamoVO;

import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {

    libroVO libro = new libroVO();

    libroDAO libroDAO = new libroDAO();

    /*libro.setAutor("Julio Cortazar");
    libro.setNombre("El reloj");
    libro.setGenero("Novela");
    libro.setIsbn(988888);
    libro.setEditorial("Galerna");
    libro.setDiscontinuo(true);

    /*int valorId = libroDAO.insertarLibro(libro);


    if (valorId == 0) {
        System.out.println("El libro no se inserto");
    } else {
        System.out.println("El libro se inserto con el id: " + valorId);
    }

    int seBorro = libroDAO.borrarLibro(libro);

        if (seBorro == 0) {
        System.out.println("El libro no se borró");
    } else {
        System.out.println("El libro se borró ");
    }
    }*/

    ArrayList<libroVO> listaDeLibros = new ArrayList<>();
    listaDeLibros = libroDAO.leerLibros(" isbn <= 78464616 and editorial like");
    for (libroVO lib : listaDeLibros)
    {
        System.out.println(lib.toString());
    }
    listaDeLibros =libroDAO.leerLibros("null"); //nombre like 'L'
    for(libroVO lib : listaDeLibros){
        System.out.println(lib.toString());
    }
    
}
}

    
