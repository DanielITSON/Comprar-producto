/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author danie
 */
public class Tarjeta {
    private String numero;
    private String banco;
    private String ciudad;
    
    public Tarjeta(String numero, String banco, String ciudad) {
      
        this.numero = numero;
        this.banco = banco;
        this.ciudad = ciudad;
    }
    
    
    public String getNumero() { return numero; }
    public String getBanco() { return banco; }
    public String getCiudad() { return ciudad; }
    
    public String getNumeroEnmascarado() {
    
        if (numero.length() >= 4) {
            return numero.substring(numero.length() - 4);
        }
       
        return numero;
    }
}
