/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import Modelo.Compra;
import Modelo.Producto;
import Modelo.Tarjeta;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author danie
 */
public class VistaConsola {
     private Scanner scanner;
    
    public VistaConsola() {
        scanner = new Scanner(System.in);
    }
    
    public void mostrarMenuPrincipal() {
        System.out.println("\n CASA LEY ");
        System.out.println("1. Ver productos disponibles");
        System.out.println("2. Agregar producto al carrito");
        System.out.println("3. Ver productos seleccionados");
        System.out.println("4. Pagar");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opcion: ");
    }
    
    public void mostrarProductos(List<Producto> productos) {
        System.out.println("\n PRODUCTOS DISPONIBLES ");
        for (int i = 0; i < productos.size(); i++) {
            System.out.println((i + 1) + ". " + productos.get(i));
        }
    }
    
    public int seleccionarProducto() {
        System.out.print("Seleccione el numero del producto: ");
        return scanner.nextInt();
    }
    
    public int solicitarCantidad() {
        System.out.print("Ingrese la cantidad: ");
        return scanner.nextInt();
    }
    
    public void mostrarProductosSeleccionados(Compra compra) {
        System.out.println("\n PRODUCTOS SELECCIONADOS ");
        List<Producto> productos = compra.getProductosSeleccionados();
        List<Integer> cantidades = compra.getCantidades();
        
        for (int i = 0; i < productos.size(); i++) {
            Producto p = productos.get(i);
            int cantidad = cantidades.get(i);
            double subtotal = p.getCosto() * cantidad;
            System.out.printf("%-15s x%d - $%.2f c/u - Subtotal: $%.2f%n", 
                p.getNombre(), cantidad, p.getCosto(), subtotal);
        }
        System.out.printf("TOTAL: $%.2f%n", compra.calcularTotal());
    }
    
    public Tarjeta solicitarDatosTarjeta() {
        scanner.nextLine();
        
        System.out.println("\n DATOS DE PAGO ");
        System.out.print("Numero de tarjeta: ");
        String numero = scanner.nextLine();
        
        System.out.print("Banco emisor: ");
        String banco = scanner.nextLine();
        
        System.out.print("Ciudad: ");
        String ciudad = scanner.nextLine();
        
        return new Tarjeta(numero, banco, ciudad);
    }
    
    public void mostrarDatosTarjeta(Tarjeta tarjeta) {
        System.out.println("\n DATOS DE LA TARJETA ");
        System.out.println("Banco: " + tarjeta.getBanco());
        System.out.println("Ciudad: " + tarjeta.getCiudad());
        System.out.println("Numero: " + tarjeta.getNumeroEnmascarado());
    }
    
    public void mostrarTicket(Compra compra) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("              TICKET DE COMPRA");
        System.out.println("=".repeat(50));
        
        
        Tarjeta tarjeta = compra.getTarjeta();
        System.out.println("DATOS DE PAGO:");
        System.out.println("  Banco: " + tarjeta.getBanco());
        System.out.println("  Ciudad: " + tarjeta.getCiudad());
        System.out.println("  Tarjeta: " + tarjeta.getNumeroEnmascarado());
        
        System.out.println("-".repeat(50));
        System.out.println("PRODUCTOS COMPRADOS:");
        
        List<Producto> productos = compra.getProductosSeleccionados();
        List<Integer> cantidades = compra.getCantidades();
        
        for (int i = 0; i < productos.size(); i++) {
            Producto p = productos.get(i);
            int cantidad = cantidades.get(i);
            double subtotal = p.getCosto() * cantidad;
            System.out.printf("  %-15s x%d  $%.2f = $%.2f%n", 
                p.getNombre(), cantidad, p.getCosto(), subtotal);
        }
        
        System.out.println("-".repeat(50));
        System.out.printf("TOTAL A PAGAR: $%.2f%n", compra.calcularTotal());
        System.out.println("=".repeat(50));
        System.out.println("GRACIAS POR SU COMPRA");
    }
    
    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
    
    public int leerEntero() {
        return scanner.nextInt();
    }
    
    public String leerLinea() {
        scanner.nextLine();
        return scanner.nextLine();
    }
}
