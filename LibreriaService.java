package com.duocuc.libreria.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.duocuc.libreria.repository.LibreriaRepository;
import com.duocuc.libreria.libreria.Libro;

@Service
public class LibreriaService {

    @Autowired
    private LibreriaRepository libreriaRepository;

    public void agregarLibro(Libro lib){
        libreriaRepository.agregarLibro(lib);
    }

    public List<Libro> getLibros(){
        return libreriaRepository.devolverLibros();
    }

    public void eliminarLibro(int idLibro){
        libreriaRepository.eliminarLibro(idLibro);
    }
}
