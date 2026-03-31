package com.duocuc.libreria.libreria;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@NoArgsConstructor
@AllArgsConstructor
@Data
public class Libro {
    private int idLibro;
    private String nombreLibro;
    private String autor;
    private int isbn;
}
