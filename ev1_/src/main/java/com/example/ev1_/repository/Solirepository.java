package com.example.ev1_.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.ev1_.modelo.Solicitudes;

@Repository
public class Solirepository {
    private List<Solicitudes> listaSolicitudes = new ArrayList<>();

    public Solirepository(){
            listaSolicitudes.add(new Solicitudes("Ignacio", "20.313.334.-7", 56, "caca", "activo", "12/01/2026", 2));
    }

    public List<Solicitudes> mostrarList(){
        return listaSolicitudes;
    }

    public Solicitudes agregar(Solicitudes nuevo){
        listaSolicitudes.add(nuevo);
        return nuevo;
    }

    public Solicitudes buscarId(Long id){
        for(Solicitudes solicitudes : listaSolicitudes){
            if (solicitudes.getId().equals(id)){
                return solicitudes;
            }
        }
        return null;
    }

    public List<Solicitudes> listarestado (String estado){
        List<Solicitudes> listestados = new ArrayList<>();
        for(Solicitudes e : listaSolicitudes){
            if(e.getEstado().equals(estado)){
                listestados.add(e);
            }
        }
        return listestados;
    }

    public List<Solicitudes> listarnivelp (Long nivelp){
        List<Solicitudes> lisnivelp = new ArrayList<>();
        for (Solicitudes p : listaSolicitudes){
            if (p.getNivelp().equals(nivelp)){
                lisnivelp.add(p);
            }
        }
        return lisnivelp;
    }
    public List<Solicitudes> listarespecialidad (String especialidad){
        List<Solicitudes> listespecia = new ArrayList<>();
        for(Solicitudes esp : listaSolicitudes){
            if(esp.getEspecialidad().equals(especialidad)){
                listespecia.add(esp);
            }
        }
        return listespecia;
    }
    public void eliminar(Long id){
        listaSolicitudes.remove(this.buscarId(id));
    }

}
