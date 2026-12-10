/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.exerciseagentea.controller;

import co.edu.sena.exerciseagentea.model.User;
import co.edu.sena.exerciseagentea.persistence.UserFacade;

/**
 *
 * @author Aprendiz
 */
public class LoginController {
    private final UserFacade userFacade;
    public LoginController() {
        this.userFacade = new UserFacade();
    }
    public User autenticar(String textoDocumento, String password) throws NumberFormatException {
        Long document = Long.parseLong(textoDocumento.trim());
        return userFacade.login(document, password);
    }
}

