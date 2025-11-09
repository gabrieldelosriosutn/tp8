/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej1;

/**
 *
 * @author delosrios
 */
public class Ej1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Cliente cliente = new Cliente("99111111", "Juan Perez");
        TarjetaCredito tarjetaCredito = new TarjetaCredito("4517617528699027");
        Pedido pedido = new Pedido(cliente);
        pedido.agregarProducto(1200, "Marcador", 2);
        pedido.agregarProducto(10000, "Pizarron");
        pedido.agregarProducto(3000, "Borrador");
        pedido.pagar(tarjetaCredito);
        pedido.cambiarEstado(EstadoPedido.EN_CAMINO);
        
    }
    
}
