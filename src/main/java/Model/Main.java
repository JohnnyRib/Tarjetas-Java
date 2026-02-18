package Model;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Joao Henrique
 */
import Model.Banco;
import Tarjetas.Tarjeta;
import Tarjetas.TarjetaCredito;
import Tarjetas.TarjetaDebito;
import java.util.Scanner;

public class Main {

    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner (System.in);
        
// 1) Crear banco solicitando su nombre
        System.out.print("Introduce el nombre del banco: ");
        String nombreBanco = sc.nextLine();
        Banco banco = new Banco(nombreBanco);

        // 2) Crear tarjetas mediante menú: 2 débito + 2 crédito, añadir automáticamente
        int debitoCreadas = 0;
        int creditoCreadas = 0;

        while (debitoCreadas < 2 || creditoCreadas < 2) {

            System.out.println("Creacion de tarjetas...");
            System.out.println("Tarjetas Debito creadas: " + debitoCreadas + "/2");
            System.out.println("Tarjetas Credito creadas: " + creditoCreadas + "/2");
            System.out.println("Elige tipo de tarjeta: (1) Debito, (2) Credito");
            System.out.print("Opcion: ");
            int tipo = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            // Evitar crear más de 2 de cada tipo
            if (tipo == 1 && debitoCreadas >= 2) {
                System.out.println("Ya has creado 2 tarjetas de debito.");
                continue;
            }
            if (tipo == 2 && creditoCreadas >= 2) {
                System.out.println("Ya has creado 2 tarjetas de credito.");
                continue;
            }
            if (tipo != 1 && tipo != 2) {
                System.out.println("Opcion invalida.");
                continue;
            }

            // Introducir titular y número
            System.out.print("Titular: ");
            String titular = sc.nextLine();

            System.out.print("Numero de tarjeta: ");
            String numero = sc.nextLine();

            // En el enunciado: saldo inicial 0€
            double saldo = 0;

            Tarjeta nueva;
            if (tipo == 1) {
                nueva = new TarjetaDebito(numero, titular, saldo);
                debitoCreadas++;
                System.out.println("Tarjeta de debito creada correctamente.");
            } else if (tipo == 2){
                nueva = new TarjetaCredito(numero, titular, saldo);
                creditoCreadas++;
                System.out.println("Tarjeta de credito creada correctamente.");
            } else {
                System.out.println("Opcion invalida, elige el tipo de tarjeta (1) Debito, (2) Credito ");
            }

            // Añadir automáticamente al banco
            banco.agregarTarjeta(numero, titular, saldo, tipo);
        }

        // 3) Realizar pagos de prueba y mostrar resultados
        System.out.println("Operaciones de prueba!");
        // Puedes cambiar montos si quieres
        double[] pagos = {100, 200, 50, 500};

        int i = 0;
        for (Tarjeta t : banco.getTarjetas()) {
            double monto = pagos[i % pagos.length];
            System.out.print("Tarjeta de " + t.getTitular() + " -> ");
            t.pagar(monto);
            i++;
        }

        // 4) Mostrar saldo final de cada tarjeta
        System.out.println("Saldo final de tarjetas:");
        banco.mostrarTarjetas();
    }
    
}
