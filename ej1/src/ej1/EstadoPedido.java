/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package ej1;

/**
 *
 * @author delosrios
 */
public enum EstadoPedido {
    
    EN_PLANTA("en planta"), EN_CAMINO("en camino"), ENTREGADO("entregado");
    final String texto;
    
    private EstadoPedido(String texto) {
        this.texto = texto;
    }
    
    String getTexto() {
        return this.texto;
    }
}
