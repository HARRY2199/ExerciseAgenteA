/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.exerciseagentea.controller;

import co.edu.sena.exerciseagentea.db.DBUser;
import co.edu.sena.exerciseagentea.model.FatteningLot;
import java.util.List;

/**
 *
 * @author H.Suarez Objetivo:controlador linea
 */
public class FatteningLotController implements IFatteningLotController {

    private DBUser dbUser = new DBUser();

    @Override
    public void insert(FatteningLot fatteningLot) throws Exception {
        if (fatteningLot == null) {
            throw new Exception("El usuario está vacío");
        }

        if ("".equals(fatteningLot.getLotCode())) {
            throw new Exception("El codigo del lote es obligatorio");
        }
        if ("".equals(fatteningLot.getBirthdate())) {
            throw new Exception("la fecha es obligatoria");
        }
        if ("".equals(fatteningLot.getInitialNumber())) {
            throw new Exception("El  obligatorio");
        }
        if ("".equals(fatteningLot.getPassword())) {
            throw new Exception("La contraseña es obligatoria");
        }
        if (fatteningLot.getRole() == null) {
            throw new Exception("El rol es obligatorio");
        }
        dbUser.insert(fatteningLot);
    }

    @Override
    public void update(FatteningLot fatteningLot) throws Exception {
        if (fatteningLot == null) {
            throw new Exception("El usuario está vacío");
        }

        if ("".equals(fatteningLot.getDocument())) {
            throw new Exception("El Documento es obligatorio");
        }
        if ("".equals(fatteningLot.getFullName())) {
            throw new Exception("El nombre es obligatorio");
        }
        if ("".equals(fatteningLot.getEmail())) {
            throw new Exception("El correo es obligatorio");
        }
        if ("".equals(fatteningLot.getPassword())) {
            throw new Exception("El Documento es obligatorio");
        }
        if (fatteningLot.getRole() == null) {
            throw new Exception("El role es obligatorio");
        }
        //verificar existencia de la linea a actualizar
        User userExist = find(fatteningLot.getId());
        if (userExist == null) {
            throw new Exception("No existe el registro a actualizar");
        }
        dbUser.update(fatteningLot);
    }

    @Override
    public void delete(int id) throws Exception {
        if (id == 0) {
            throw new Exception("El id es obligatorio");
        }

        //verificar existencia de la linea a eliminar
        FatteningLot fatteningLotExist = find(id);
        if (fatteningLotExist == null) {
            throw new Exception("No existe el registro a eliminar");
        }

        dbUser.delete(id);
    }

    @Override
    public FatteningLot find(int id) throws Exception {
        if (id == 0) {
            throw new Exception("El id es obligatorio");
        }

        return dbUser.find(id);
    }

    @Override
    public List<FatteningLot> findAll() throws Exception {
        return dbUser.findAll();
    }

}
