package com.example.bibliotecaduoc.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // COMBINA VARIAS ANOTACIONES DE LOMBOK
@AllArgsConstructor // GENERA AUTOMATICAMENTE CONSTRUCTORES DE TODOS LOS CAMPOS DE LA CLASE
@NoArgsConstructor // GENERA AUTOMATICAMENTE CONSTRUCTORES SIN ARGUMENTOS

public class Libro {
    private int id;
    private String isbn;
    private String titulo;
    private String editorial;
    private int fechaPublicacion;
    private String autor;

}
