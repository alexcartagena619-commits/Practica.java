/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica1;

import java.awt.Component;
import javax.swing.JOptionPane;

/**
 *
 * @author chach
 */
public class Practica1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         System.out.println("HOLA MUNDO ");
        Component parentComponent=null ;
        // TODO code application logic here
        JOptionPane.showMessageDialog(parentComponent,"Hola 👋");

        // --- EJEMPLO POO: Clase básica con atributos y métodos ---
        // Crear un objeto de la clase Saludador
        Saludador s1 = new Saludador("Hola Mundo desde POO");
        // Llamar al método del objeto (también en ventana emergente)
        s1.saludar(parentComponent);
    }

}

// Clase básica (Plantilla)
class Saludador {
    // Atributo (característica)
    String mensaje;

    // Constructor: asigna valor al atributo al crear el objeto
    Saludador(String msg) {
        mensaje = msg;
    }

    // Método (comportamiento) - muestra en consola y en ventana emergente
    void saludar(java.awt.Component parent) {
        System.out.println(mensaje);
        JOptionPane.showMessageDialog(parent, mensaje, "POO - Saludador", JOptionPane.INFORMATION_MESSAGE);
    }
}
