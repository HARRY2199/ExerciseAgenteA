/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package co.edu.sena.exerciseagentea.controller;

import co.edu.sena.exerciseagentea.model.FatteningLot;
import java.util.List;

/**
 * Fecha: 06/12/2026
 * @author H.Suarez
 * Objetivo: funciones lote de engorde
 */
public interface IFatteningLotController {
    void insert(FatteningLot fatteningLot) throws Exception;
    void update(FatteningLot fatteningLot) throws Exception;
    void delete(int id) throws Exception;
    FatteningLot find(int id) throws Exception;
    List<FatteningLot> findAll() throws Exception;
}