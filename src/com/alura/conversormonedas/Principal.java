package com.alura.conversormonedas;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;
        Conversor conversor = new Conversor();

        while (true){
            try {
                conversor.mostrarMenu();
                opcion = scanner.nextInt();
                if (opcion == 7){
                    System.out.println("Gracias por usar el conversor");
                    break;
                }
                switch (opcion){
                    case 1:
                        conversor.convertir("USD", "ARS",scanner);
                        break;
                    case 2:
                        conversor.convertir("ARS", "USD",scanner);
                        break;
                    case 3:
                        conversor.convertir("USD", "BRL",scanner);
                        break;
                    case 4:
                        conversor.convertir("BRL", "USD",scanner);
                        break;
                    case 5:
                        conversor.convertir("USD", "COP",scanner);
                        break;
                    case 6:
                        conversor.convertir("COP", "USD",scanner);
                        break;
                    default:
                        System.out.println("Opción inválida");
                }
            }catch (InputMismatchException e){
                System.out.println("Error, elija un numero como respuesta\n" +e);
                scanner.nextLine();
            }
        }
    }
}
