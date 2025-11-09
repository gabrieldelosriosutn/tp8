/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej1;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author delosrios
 */
public class Pedido implements Pagable {
    private Cliente cliente;
    private EstadoPedido estado = EstadoPedido.EN_PLANTA;
    private boolean pagado = false;
    private List<Producto> productos = new ArrayList<>();

    
    public Pedido(Cliente cliente) {
        this.cliente = cliente;
    }
    
    void agregarProducto(double precio, String nombre){
        this.productos.add(new Producto(precio, nombre));
    }
    
    void agregarProducto(double precio, String nombre, int unidades){
        this.productos.add(new Producto(precio, nombre,unidades));
    }
        
    @Override
    public double calcularTotal() {
        double total = 0;
        for(Producto p : productos) {
            total += p.calcularTotal();
        }
        return total;
    }
    
    void cambiarEstado(EstadoPedido estado) {
        if(estado.ordinal() > this.estado.ordinal()) {
            this.estado = estado;
            cliente.notificar();
        }
    }
    
    void pagar(MedioDePago medioDePago) {
        double montoAPagar = medioDePago.aplicarDescuento(calcularTotal());
        medioDePago.procesarPago(montoAPagar);
    }
    
    
}
