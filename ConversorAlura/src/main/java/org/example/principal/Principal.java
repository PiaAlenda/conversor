package org.example.principal;

import org.example.service.CurrencyConverterService;

import java.util.Scanner;

public class Principal {

    private final Scanner scanner = new Scanner(System.in);
    private final CurrencyConverterService service =
            new CurrencyConverterService();

    public void start() {

        int option;

        do {
            System.out.println("""
                    ***********************************
                    1) Dólar => Peso argentino
                    2) Peso argentino => Dólar
                    3) Dólar => Real brasileño
                    4) Real brasileño => Dólar
                    5) Dólar => Peso colombiano
                    6) Peso colombiano => Dólar
                    7) Salir
                    ***********************************
                    Elija una opción válida:
                    """);

            option = scanner.nextInt();

            if (option >= 1 && option <= 6) {
                System.out.print("Ingrese el valor que deseas convertir: ");
                double amount = scanner.nextDouble();

                processOption(option, amount);
            }

        } while (option != 7);

        System.out.println("Programa finalizado.");
    }

    private void processOption(int option, double amount) {

        String from = "";
        String to = "";

        switch (option) {
            case 1 -> { from = "USD"; to = "ARS"; }
            case 2 -> { from = "ARS"; to = "USD"; }
            case 3 -> { from = "USD"; to = "BRL"; }
            case 4 -> { from = "BRL"; to = "USD"; }
            case 5 -> { from = "USD"; to = "COP"; }
            case 6 -> { from = "COP"; to = "USD"; }
        }

        double result = service.convert(from, to, amount);

        System.out.printf("""
                            %.2f %s equivale a %.2f %s
                            """, amount, from, result, to);
    }
}
