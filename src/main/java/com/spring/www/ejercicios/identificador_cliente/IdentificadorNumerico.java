package com.spring.www.ejercicios.identificador_cliente;

import java.util.Scanner;

public class IdentificadorNumerico {

    public static void main(String[] args) {

        ValidateCustomerId validateCustomerId = new ValidateCustomerId();

        try (Scanner scanner = new Scanner(System.in)) {

            boolean valor;

            do {

                System.out.print("Ingrese un ID de cliente numérico: ");

                String customerId = scanner.nextLine();

                valor = validateCustomerId.executeValidateCustomerId(customerId);

                if (valor) {
                    System.out.println("Valor numérico correcto, muy bien");
                } else {
                    System.out.println("Valor no válido, intente otra vez");
                }

            } while (!valor);
        }
    }
}