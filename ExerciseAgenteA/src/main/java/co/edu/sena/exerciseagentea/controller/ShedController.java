/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.exerciseagentea.controller;

import co.edu.sena.exerciseagentea.model.Shed;
import co.edu.sena.exerciseagentea.persistence.ShedFacade;

import java.util.List;



/**
 * Fecha:28/10/2026
 * @author H.Suarez
 * Autor: este es el controlador de galpon.
 */
public  class ShedController implements IShedController{
    private ShedFacade shedFacade = new ShedFacade();
    
    public ShedController(){
        
    }

    @Override
    public void insert(Shed shed) throws Exception {
        if (shed == null)
        {
            throw new UnsupportedOperationException("El gapon esta vacio");
        }
        
        if (shed.getId() == 0)
        {
            throw new Exception("El Número es obligatorio");
            
        }
        if(" ".equals(shed.getStatus()))
        {
            throw new Exception("El estado es obligatorio");
        }
        
        shedFacade.create(shed);
    }

    @Override
    public void update(Shed shed) throws Exception {
        if (shed == null)
        {
            throw new UnsupportedOperationException("El gapon esta vacio");
        }
        
        if (shed.getId() == 0)
        {
            throw new Exception("El Número es obligatorio");
            
        }
        if(" ".equals(shed.getStatus()))
        {
            throw new Exception("El estado es obligatorio");
        }
        
         //verificar existencia del galpon a actualizar
         Shed shedExist = find(shed.getId());
         if(shedExist == null)
         {
             throw new Exception("NO existe el registro a actualizar");
         }
         shedFacade.edit(shed);
    }

    @Override
    public void delete(int id) throws Exception {
        if(id == 0)
        {
           throw new UnsupportedOperationException("Not supported yet."); 
        }
           //verificar existencia del galpon a Eliminar
        Shed shedExist = find(id);
         if(shedExist == null)
         {
             throw new Exception("NO existe el registro a actualizar");
         }
         shedFacade.remove(shedExist);
    }

    @Override
    public Shed find(int id) throws Exception {
        
        if(id == 0)
        {
             throw new UnsupportedOperationException("El numero es obligatorio"); 
        }
        return shedFacade.find(id);
    }

    @Override
    public List<Shed> findAll() throws Exception {
        
        return shedFacade.findAll();
    }
}

