package com.LuisRoa.repository;

//import java.lang.reflect.Array;
//import java.util.Arrays;
//si se llega a ocupar la lista

import java.util.ArrayList;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.LuisRoa.model.Elemento;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Repository
public class ElementoRepository {
    private List<Elemento> listaElementos = new ArrayList<>();

    public List<Elemento> leerTodos(){
    return listaElementos; 
    }

    public Elemento guardaElemento(Elemento elementito){
        listaElementos.add(elementito);
        return elementito;
    }

    public Elemento buscarporId(int id){
        for(Elemento element : listaElementos){
            if (element.getId()==id) {
                return element;
            }
        }
        return null;
    }

    public Elemento modificarElemento (int id, Elemento elemento){
        Elemento elementomodificado=buscarporId(id);
        if (elementomodificado != null) {
        elementomodificado.setNombreElemento(elemento.getNombreElemento());
        elementomodificado.setCantidadElemento(elemento.getCantidadElemento());
        elementomodificado.setDisponibilidadElemento(elemento.isDisponibilidadElemento());
        elementomodificado.setFechadeCreacionElemento(elemento.getFechadeCreacionElemento());
        elementomodificado.setTipoElemento(elemento.getTipoElemento());
        elementomodificado.setResponsableElemento(elemento.getResponsableElemento());
        
        return elementomodificado;
    }
    
    return null;
}

    
    public boolean eliminarElemento(int id){
        return listaElementos.removeIf(b->b.getId()==id);
    }


    public int numerodeElementos(){
        return listaElementos.size();
    }


    //public void cargarElementos(){
    //    listaElementos=new ArrayList<>(Arrays.asList()){
    //        new Elemento("elemento1",3,false,)
    //    }
    //}

}
