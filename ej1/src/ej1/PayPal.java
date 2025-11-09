/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej1;

/**
 *
 * @author delosrios
 */
public class PayPal implements MedioDePago {
    private String numeroCuenta;
    
    public PayPal(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }
    
    @Override
    public double aplicarDescuento(double monto) {
        return monto * 0.95;
    }
}
