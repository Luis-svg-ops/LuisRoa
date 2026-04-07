package com.LuisRoa.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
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





@Data
@RestController
@RequestMapping("api/v1/Elementos")

public class ElementoController {
    
    @Autowired
    private ElementoService elementoService;

    @GetMapping
    public List<Elemento>getElementos(){
        return elementoService.readALL();
    }
    
    @PostMapping
    public Elemento postMethodName(@RequestBody Elemento elemento) {

        return elementoService.create(elemento);

    }



   // @PostMapping
    //public ResponseEntity<?>postLibro(@valid @RequestBody Elemento elemento){
   //     Elemento nuevElemento=elementoService.create(elemento);
    //    return "resp".status(HttpsStatus.CREATED).body(nuevElemento);
    //}
    //bucha no salio



    //@GetMapping("{id}")
    //public Elemento buscarporId(@PathVariable int id) {
    //    return ElementoService.readbyId(id);
    //}
    @GetMapping
    public ResponseEntity<?> buscarporId(@PathVariable int id) {
        List<Elemento> lista = elementoService.readALL();

        if (lista.isEmpty()) {
            return ResponseEntity
                    .status(404)
                    .body("Recursos no encontrados");
        }

        return ResponseEntity.ok(lista);
    }






    
    @PutMapping("{id}")
    public String puElemento(@PathVariable int id){
        if (elementoService.delete(id)) {
            return "libro eliminado";
        }
        return "no fue posible eliminarlo";
    }

    @GetMapping("contar")
    public int contarElemento(){
        return elementoService.contarElemento();
    }
    
    //@GetMapping("seed")
    //public String getSeed() {
    //    elementoService.cargarElementos();
    //    return "se cargaron los datos";
    //}
    
}
