/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Compra;
import Modelo.Producto;
import Modelo.Tarjeta;
import Vista.VistaConsola;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author danie
 */
public class ControladorCompra {
    private VistaConsola vista;
    private List<Producto> productos;
    private Compra compraActual;
    
    public ControladorCompra() {
        this.vista = new VistaConsola();
        this.compraActual = new Compra();
        inicializarProductos();
    }
    
    private void inicializarProductos() {
        productos = new ArrayList<>();
        productos.add(new Producto("Laptop", 1500.00));
        productos.add(new Producto("Mouse", 25.50));
        productos.add(new Producto("Teclado", 45.00));
        productos.add(new Producto("Monitor", 300.00));
        productos.add(new Producto("Auriculares", 80.00));
    }
    
    public void iniciar() {
        int opcion;
        
        do {
            vista.mostrarMenuPrincipal();
            opcion = vista.leerEntero();
            
            switch (opcion) {
            case 1:
            vista.mostrarProductos(productos);
            break;
                    
            case 2:
            agregarProductoAlCarrito();
            break;
                    
            case 3:
            vista.mostrarProductosSeleccionados(compraActual);
            break;
                    
            case 4:
            procesarPago();
            break;
                   
            case 5:
            vista.mostrarMensaje("Hasta luego!");
            break;
            }
            
        } while (opcion != 5);
    }
    
    private void agregarProductoAlCarrito() {
        if (productos.isEmpty()) {
            vista.mostrarMensaje("No hay productos disponibles.");
            return;
        }
        
        vista.mostrarProductos(productos);
        int seleccion = vista.seleccionarProducto() - 1;
        
        if (seleccion >= 0 && seleccion < productos.size()) {
            int cantidad = vista.solicitarCantidad();
            if (cantidad > 0) {
                Producto productoSeleccionado = productos.get(seleccion);
                compraActual.agregarProducto(productoSeleccionado, cantidad);
                vista.mostrarMensaje("Producto agregado al carrito: " + 
                    productoSeleccionado.getNombre() + " x" + cantidad);
            } 
        } 
    }
    
    private void procesarPago() {
        if (compraActual.getProductosSeleccionados().isEmpty()) {
            vista.mostrarMensaje("No hay productos en el carrito.");
            return;
        }
        
       
        vista.mostrarProductosSeleccionados(compraActual);
        
        
        Tarjeta tarjeta = vista.solicitarDatosTarjeta();
        compraActual.setTarjeta(tarjeta);
        
      
        vista.mostrarDatosTarjeta(tarjeta);
        
        
        vista.mostrarMensaje("\n Confirmar pago? (si/no): ");
        String confirmacion = vista.leerLinea();
        
        if (confirmacion.equalsIgnoreCase("si")) {
            vista.mostrarTicket(compraActual);
        
            compraActual = new Compra();
        } else {
            vista.mostrarMensaje("Pago cancelado.");
        }
    }
}
