package com.duocuc.libreria.repository;

import java.util.ArrayList;
import java.util.List;

import com.duocuc.libreria.libreria.Libro;
import org.springframework.stereotype.Repository;

@Repository
public class LibreriaRepository {

    private List<Libro> listaLibros = new ArrayList<>();

    public void agregarLibro(Libro lib){
        listaLibros.add(lib);
    }

    public List<Libro> devolverLibros(){
        return listaLibros;
    }

    public void eliminarLibro(int idLibro){
        listaLibros.removeIf(libro -> libro.getIdLibro() == idLibro);
    }

}
