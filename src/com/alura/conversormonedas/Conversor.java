package com.alura.conversormonedas;

import java.util.Scanner;

public class Conversor {
    ConsultaMoneda consulta = new ConsultaMoneda();

    public void mostrarMenu(){
        System.out.println("""
                **********************************************
                Sea bienvenido al Conversor de Moneda =D
                
                1) Dólar ==> Peso argentino
                2) Peso argentino ==> Dólar
                3) Dólar ==> Real brasileño
                4) Real brasileño ==> Dólar
                5) Dólar ==> Peso colombiano
                6) Peso colombiano ==> Dólar
                7) Salir
                
                Elija una opción válida:
                **********************************************
                """);
    }

    public void convertir(String base, String destino, Scanner scanner){
        System.out.println("Ingrese el monto: ");

        double monto = scanner.nextDouble();
        Moneda moneda = consulta.buscarMoneda(base);

        if (!"success".equals(moneda.result())){
            System.out.println("Error al obtener datos de la API");
            return;
        }
        Double tasa = moneda.conversion_rates().get(destino);

        if (tasa == null){
            System.out.println("Moneda no disponible");
            return;
        }

        double resultado = monto*tasa;
        System.out.println("Resultado: "+resultado+" "+destino);
    }
}
