package com.LuisRoa.model;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicInteger;


import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor

public class Elemento {
    
    //@NotBlank(message = "El nombre es obligatorio")
    //@Size(min = 2, max = 50, message = "El nombre debe tener entre 2 y 50 caracteres")
    private String nombreElemento;
    private boolean disponibilidadElemento;
    private String responsableElemnto;
    private LocalDateTime fechadeCreacionElemento;
    private String tipoElemento;
    private String cantidadElemento;

    private static final AtomicInteger contador = new AtomicInteger(1);

    private int id;

    
    public Elemento (String nombreElemento,boolean disponibilidadElemento,String responsableElemnto,LocalDateTime fechadeCreacionElemento,String tipoElemento, String cantidadElemento ) {

        this.id=contador.getAndIncrement();
        this.disponibilidadElemento=disponibilidadElemento;
        this.responsableElemnto=responsableElemnto;
        this.fechadeCreacionElemento=fechadeCreacionElemento;
        this.tipoElemento=tipoElemento;
        this.cantidadElemento=cantidadElemento;

    }

    
    




}
