/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

import java.util.logging.Level;
import java.util.logging.Logger;

import ui.Login;

/**
 * 
 *
 * @author Grupo 5
 */
public class QuickDeliveryApp {

    private static final Logger logger = Logger.getLogger(QuickDeliveryApp.class.getName());

    public static void main(String[] args) {
        Thread.setDefaultUncaughtExceptionHandler((hilo, excepcion) -> {
            logger.log(Level.SEVERE,
                    "Excepcion no controlada en el hilo \"" + hilo.getName() + "\"",
                    excepcion);
        });

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                Login login = new Login();
                login.setLocationRelativeTo(null);
                login.setVisible(true);
            }
        });
    }
}
