/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Saludo;

/**
 *
 * @author chach
 */
public class Saludo {
    //a) DECLARAR ATRIBUTOS: 1) DATOS PRIMITIVOS 2) DATOS COMPLEJOS O 
    //VARIABLES GLOBALES
    public String idioma;
    public String apellido;
    public String cedula;
    public Autor autor;
    public String direccion;
    public String mensaje;
    public String destinatario;
    public String Autor;
    //b) METODOS 1) CONSTRUCTORES 2)ENCAPSULAMIENTO GET Y SET 3) LOGICA DE NEGOCIO
    //METODOS PUEDEN SER DE RETORNO
    public String saludarRetorno(){
        
        return "Mensaje:"+mensaje+"\n"+"Autor:"+autor+ "\n"+
                "este mensaje es para:"+destinatario;
    }
}
