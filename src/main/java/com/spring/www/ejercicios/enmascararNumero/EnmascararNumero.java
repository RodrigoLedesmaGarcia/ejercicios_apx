package com.spring.www.ejercicios.enmascararNumero;

import java.util.Scanner;

public class EnmascararNumero {
    public static void main(String[] args) {

        MaskCardNumber maskCardNumber = new MaskCardNumber();

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa un número de tarjeta de credito: ");
        String numero = scanner.nextLine();

        System.out.println(" ");
        System.out.println("Numero sin enmascarar: "+numero);
        System.out.print("El número de tarjeta en mascarado es: ");
        String mascara = maskCardNumber.executeMaskCardNumber(numero);
        System.out.println(mascara);
    }
}
