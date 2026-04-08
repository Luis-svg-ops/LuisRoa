package com.LuisRoa.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.LuisRoa.model.Elemento;
import com.LuisRoa.service.ElementoService;

import lombok.Data;
//import org.springframework.web.bind.annotation.RequestParam;






@RestController
@RequestMapping("api/v1/Elementos")

public class ElementoController {
    
    @Autowired
    private ElementoService elementoService;

    @GetMapping
    public List<Elemento> getElementos() {
        return elementoService.readALL();
    }
    
    @PostMapping
    public ResponseEntity<Elemento> postElemento(@RequestBody Elemento elemento) {
        Elemento nuevo = elementoService.create(elemento);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable int id) {
        Elemento elemento = elementoService.readbyId(id);
        if (elemento == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Elemento no encontrado");
        }
        return ResponseEntity.ok(elemento);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> modificarElemento(@PathVariable int id, @RequestBody Elemento elemento) {
        Elemento modificado = elementoService.updateElemento(id, elemento);
        if (modificado != null) {
            return ResponseEntity.ok(modificado);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se pudo modificar: ID no encontrado");
    }


        @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarElemento(@PathVariable int id) {
        if (elementoService.delete(id)) {
            return ResponseEntity.ok("Elemento eliminado");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No fue posible eliminarlo");
    }





}
