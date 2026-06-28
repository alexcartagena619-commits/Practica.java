/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica1;

import Saludo.Saludo;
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
        Component parentComponent = null;
        // TODO code application logic here
        JOptionPane.showMessageDialog(parentComponent, "Hola 👋");

        // --- EJEMPLO POO: Clase básica con atributos y métodos ---
        // Crear un objeto de la clase Saludador
       // Saludador s1 = new Saludador("Hola Mundo desde POO");
        // Llamar al método del objeto (también en ventana emergente)
       // s1.saludar(parentComponent);

        Saludo o1 = new Saludo();
        o1.idioma = "Español";
        o1.mensaje = "Hola hoy es jueves";
        o1.autor = "Pepito Perez";
        o1.destinatario = "Estudiantes de POO de la carrera TSDS";
        System.out.println(o1.saludarRetorno());
        
        
        Saludo o2 = new Saludo();
        o2.idioma = "Español";
        o2.mensaje = "Hola hoy es jueves";
        o2.autor = "Pepito Perez";
        o2.destinatario = "Estudiantes de POO de la carrera TSDS";
        System.out.println(o1.saludarRetorno());
        
    }

}
