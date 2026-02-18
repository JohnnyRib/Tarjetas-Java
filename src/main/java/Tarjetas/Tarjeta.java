/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tarjetas;

/**
 *
 * @author Joao Henrique
 */
public class Tarjeta {
    
   
protected String nombre;
protected String titular;
protected double saldo;

    public Tarjeta(String nombre, String titular, double saldo) {
        this.nombre = nombre;
        this.titular = titular;
        this.saldo = saldo;
    }

public void pagar(double monto){

    if (monto <= saldo){
        saldo -= monto;
        System.out.println("Pago de " + monto + "Euros, realizados");
    } else {
        System.out.println("Saldo insuficiente");
    }
    
}

public double consultar( ){
    System.out.println("Saldo actual de " + saldo + " Euros");
    return saldo;
} 

    public String getNombre() {
        return nombre;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }


    
}
