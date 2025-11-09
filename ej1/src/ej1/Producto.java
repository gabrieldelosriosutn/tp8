/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej1;

/**
 *
 * @author delosrios
 */
public class Producto implements Pagable {
    private String nombre;
    private double precio;
    private int unidades = 1;
    
    public Producto(double precio, String nombre) {
        this.precio = precio;
        this.nombre = nombre;
    }
    
    public Producto(double precio, String nombre, int unidades) {
        this(precio, nombre);
        this.unidades = unidades;
    }
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getUnidades() {
        return unidades;
    }

    public void setUnidades(int unidades) {
        this.unidades = unidades;
    }

    @Override
    public double calcularTotal() {
        return precio * unidades;
    }
    
}
