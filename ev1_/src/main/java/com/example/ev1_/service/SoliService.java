package com.example.ev1_.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ev1_.modelo.Solicitudes;
import com.example.ev1_.repository.Solirepository;

@Service
public class SoliService {
    @Autowired
    private Solirepository solirepository;

    public Solicitudes sumarSolicitudes(Solicitudes s){
        return solirepository.agregar(s);
    }
    public Solicitudes borrarSolicitudes(Long id){
        return solirepository.eliminar(id);
    }
    public Solicitudes encontrar(Long id){
        return solirepository.buscarId(id);
    }
    public List<Solicitudes> buscarestado(String estado){
        return solirepository.listarestado(estado);
    }


}
