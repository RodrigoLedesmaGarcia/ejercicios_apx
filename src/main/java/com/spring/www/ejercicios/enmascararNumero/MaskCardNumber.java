package com.spring.www.ejercicios.enmascararNumero;

public class MaskCardNumber {

    public String executeMaskCardNumber(String cardNumber) {

        if (cardNumber == null || !cardNumber.matches("\\d{16}")) {
            throw new IllegalArgumentException("Número de tarjeta inválido");
        }

        return "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
    }

}
