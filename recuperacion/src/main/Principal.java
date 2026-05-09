package main;

import vista.VentanaLogin;
import controlador.LoginController;

public class Principal {
    public static void main(String[] args) {
        VentanaLogin vl = new VentanaLogin();
        new LoginController(vl);
        vl.setVisible(true);
    }
}