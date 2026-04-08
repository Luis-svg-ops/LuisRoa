package com.LuisRoa.model;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicInteger;


import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor

public class Elemento {
    //cambios realizados
    //@NotBlank(message = "El nombre es obligatorio")
    //@Size(min = 2, max = 50, message = "El nombre debe tener entre 2 y 50 caracteres")
    private int id;
    private String nombreElemento;
    private boolean disponibilidadElemento;
    private String responsableElemento;
    private LocalDateTime fechadeCreacionElemento;
    private String tipoElemento;
    private String cantidadElemento;
    

    private static final AtomicInteger contador = new AtomicInteger(1);
    

    
    

        public Elemento (String nombreElemento, boolean disponibilidadElemento, String responsableElemento, LocalDateTime fechadeCreacionElemento, String tipoElemento, String cantidadElemento) {
        this.id = contador.getAndIncrement();
        this.nombreElemento = nombreElemento; // Faltaba esta asignación
        this.disponibilidadElemento = disponibilidadElemento;
        this.responsableElemento = responsableElemento;
        this.fechadeCreacionElemento = fechadeCreacionElemento;
        this.tipoElemento = tipoElemento;
        this.cantidadElemento = cantidadElemento;

    }

    
    




}
