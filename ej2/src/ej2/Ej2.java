/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej2;

/**
 *
 * @author delosrios
 */
public class Ej2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        divisionSegura(1,0);
        divisionSegura(4,2);
        int a = cadenaAInt("hola");
        System.out.println(a);
        int b = cadenaAInt("1999");
        System.out.println(b);
        LectorDeArchivos lectorDeArchivos = new LectorDeArchivos();
        lectorDeArchivos.leerArchivo("asdf.txt");
        lectorDeArchivos.leerArchivo("archivo.txt");
        int edad = 0;
        try {
            edad = verificarEdad(-1);
        } catch(EdadInvalidadException e) {
            System.out.println("Error: edad invalida");
        }
        try {
            edad = verificarEdad(10);
        } catch(EdadInvalidadException e) {
            System.out.println("Error: edad invalida");
        }
        System.out.println("edad: " + edad);
        lectorDeArchivos.leerArchivoWithResources("asdf.txt");
        lectorDeArchivos.leerArchivoWithResources("archivo.txt");
    }
    
    public static void divisionSegura(double dividendo, double divisor) {
        try {
            if(divisor == 0){
                throw new ArithmeticException("Error: no es posible dividir entre 0");
            }
            System.out.println(dividendo/divisor);
        } catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }
    }
    
    public static int cadenaAInt(String cadena) {
        int integer = 0;
        try {
            integer = Integer.parseInt(cadena);
        }catch(NumberFormatException e){
            System.out.println("Error: no es posible convertir la cadena \"" + cadena + "\" a int");
        }
        return integer;
    }
    
    public static int verificarEdad(int edad){
        if(edad < 0 || edad > 120) {
            throw new EdadInvalidadException();
        }
        return edad;
    }

}
