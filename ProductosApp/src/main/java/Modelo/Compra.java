/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author danie
 */
public class Compra {
    private List<Producto> productosSeleccionados;
    private List<Integer> cantidades;
    private Tarjeta tarjeta;
    
    public Compra() {
        productosSeleccionados = new ArrayList<>();
        cantidades = new ArrayList<>();
    }
    
    public void agregarProducto(Producto producto, int cantidad) {
        productosSeleccionados.add(producto);
        cantidades.add(cantidad);
    }
    
    public void setTarjeta(Tarjeta tarjeta) {
        this.tarjeta = tarjeta;
    }
    
    public double calcularTotal() {
        double total = 0;
        for (int i = 0; i < productosSeleccionados.size(); i++) {
            total += productosSeleccionados.get(i).getCosto() * cantidades.get(i);
        }
        return total;
    }
    
    public List<Producto> getProductosSeleccionados() {
        return productosSeleccionados;
    }
    
    public List<Integer> getCantidades() {
        return cantidades;
    }
    
    public Tarjeta getTarjeta() {
        return tarjeta;
    }
}
