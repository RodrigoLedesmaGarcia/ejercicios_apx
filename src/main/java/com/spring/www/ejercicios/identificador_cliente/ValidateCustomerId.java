package com.spring.www.ejercicios.identificador_cliente;

/*
crear un método que valide que un id de un cliente sea unicamenete númerico Y NO alfanumerico
 */

public class ValidateCustomerId {

    public boolean executeValidateCustomerId(String customerId) {
        return customerId != null && customerId.matches("[0-9]+");
    }
}
