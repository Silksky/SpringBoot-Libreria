package com.duocuc.libreria.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.duocuc.libreria.libreria.Libro;
import com.duocuc.libreria.service.LibreriaService;

@RestController
@RequestMapping("api/v1/libros")
public class LibreriaController {

    @Autowired
    private LibreriaService libreriaService;

    @PostMapping
    public void agregarLibro(@RequestBody Libro lib){
        libreriaService.agregarLibro(lib);
    }

    @GetMapping
    public List<Libro> mostrarLibros(){
        return  libreriaService.getLibros();
    }

    @DeleteMapping("/{idLibro}")
    public void eliminarLibro(@PathVariable int idLibro){
        libreriaService.eliminarLibro(idLibro);
    }
}


