package Model;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Joao Henrique
 */

import Tarjetas.Tarjeta;
import Tarjetas.TarjetaCredito;
import Tarjetas.TarjetaDebito;
import java.util.ArrayList;
import java.util.Scanner;

public class Banco {

    private String nombre;
    private ArrayList <Tarjeta> tarjetas;

    public Banco(String nombre) {
        this.nombre = nombre;
        this.tarjetas = new ArrayList<>();
    }

  public void agregarTarjeta(String numero, String titular, double saldo , int tipo){
      Scanner sc = new Scanner(System.in);
     
      Tarjeta nuevo = null;
      System.out.println("Crea una tarjeta");
      System.out.println("Insira el tipo de Tarjeta que deseas crear, Debito (incira 1), Credito (incira 2)");
      tipo = sc.nextInt();
      
      if (tipo == 1){
          nuevo= new TarjetaDebito(nombre,titular,saldo);
      }else if (tipo == 2){
          nuevo = new TarjetaCredito(nombre,titular,saldo);        
      }else{
          System.out.println("Opcion invalida, solo puedes criar tarjetas de Credito(2), o de Debito (1)");
      }
      
      tarjetas.add(nuevo);
      System.out.println("Tarjeta creada correctamente");
  }

  public void mostrarTarjetas(){
  
      System.out.println("Lista de tarjetas del Banco: ");
      
      for(Tarjeta t : tarjetas){
          System.out.println("Titular: " + t.getTitular());
          System.out.println("Nombre: " + t.getNombre());
          
          double saldo = t.getSaldo();
          System.out.println("Saldo disponible :" + saldo+ " Euros");
      }
      
  }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Tarjeta> getTarjetas() {
        return tarjetas;
    }
   
    
    
}
