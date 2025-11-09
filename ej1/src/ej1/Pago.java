/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ej1;

/**
 *
 * @author delosrios
 */
public interface Pago {
    default void procesarPago(double monto) {
        System.out.println("Procesando el pago por el monto: " + monto + "...");
        System.out.println("EXITO");
    }
}
