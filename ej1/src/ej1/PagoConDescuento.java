/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ej1;

/**
 *
 * @author delosrios
 */
public interface PagoConDescuento {
    default double aplicarDescuento(double monto) {
        return monto;
    }
}
