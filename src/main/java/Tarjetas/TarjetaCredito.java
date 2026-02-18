/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tarjetas;

/**
 *
 * @author Joao Henrique
 */
public class TarjetaCredito extends Tarjeta{

private double limiteCredito = 2000 ;
private double creditoUsado = 0;
private double credito = limiteCredito - creditoUsado ;

    public TarjetaCredito(String nombre, String titular, double saldo) {
        super(nombre, titular, saldo);
    }

    @Override
    public void pagar(double monto){
        if(monto <= credito){
            creditoUsado += monto;
            System.out.println("Operacion de " + monto + " Euros realizada.");
        } else {
            System.out.println("Operacion rechazada.");
        }
    }

    @Override
    public double consultar(){
        System.out.println("Saldo actual de " + saldo + " Euros, y Creditos actual de " + credito + " Euros.");
       return saldo + credito ;
    }
    
    
}
