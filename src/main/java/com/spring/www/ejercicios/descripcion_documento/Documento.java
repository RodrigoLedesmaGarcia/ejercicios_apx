package com.spring.www.ejercicios.descripcion_documento;

import java.util.Scanner;

public class Documento {

    public static void main(String[] args) {

        DocumentGetDescription documentGetDescription = new DocumentGetDescription();

        try (Scanner scanner = new Scanner(System.in)) {

            String valor;

            do {

                System.out.println("=== TIPOS DE DOCUMENTOS ===");
                System.out.println("1. NIE");
                System.out.println("2. NIF");
                System.out.println("3. RFC");
                System.out.println("4. CURP");

                System.out.print("Ingrese el código del documento: ");

                String documento = scanner.nextLine().trim();

                valor = documentGetDescription.executeDocumentGetDescription(documento);

                if (!"UNKNOWN".equals(valor)) {
                    System.out.println("Tipo de documento: " + valor);
                } else {
                    System.out.println("\n "+"Documento no válido, intente otra vez" + "\n ");
                }

            } while ("UNKNOWN".equals(valor));
        }
    }
}