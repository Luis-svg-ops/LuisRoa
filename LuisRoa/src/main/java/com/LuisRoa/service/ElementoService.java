package com.LuisRoa.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.LuisRoa.model.Elemento;
import com.LuisRoa.repository.ElementoRepository;

@Service
public class ElementoService {
    @Autowired
    private ElementoRepository elementoRepository;

    public List<Elemento>readALL(){
        return elementoRepository.leerTodos();
    }

    public Elemento create(Elemento elemento){
        return elementoRepository.guardaElemento(elemento);
    }

    public Elemento readbyId(int id){
        return elementoRepository.buscarporId(id);
    }

    public Elemento updateElemento(int id, Elemento elemento){
        return elementoRepository.modificarElemento(id, elemento);
    }

    public boolean delete(int id){
        return elementoRepository.eliminarElemento(id);
    }


    public int contarElemento(){
        return elementoRepository.numerodeElementos();
    }

    //public void datosaMano(){
    //    elementoRepository.cargarElementos();
    //}


}
