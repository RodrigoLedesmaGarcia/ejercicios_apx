package com.spring.www.ejercicios.correoelectronico;

import java.util.Scanner;

public class Correo {
    public static void main(String[] args) {

        ValidateEmail email = new ValidateEmail();

        Scanner scanner = new Scanner(System.in);

       // System.out.print("Ingresa un correo electronico: ");
       // String correo = scanner.nextLine();

        String correo = null; //"rodrigo@bbva.com";

        boolean validacion = email.executeValidateEmail(correo);

        System.out.println(" ");

        try {
            if (validacion){
                System.out.println("correo: "+correo+" valido");
                System.out.println("Fin de la ejecucion");
            } else {
                System.out.println("correo: "+correo+ " NO valido");
                System.out.println("Intente de nuevo");
                main(args);
            }
        } catch (RuntimeException e){
            System.out.println("ha ocurrido un error...");
        }

        System.out.println(" ");
        System.out.println("app continua funcionando...");
        System.exit(0);
    }
}
