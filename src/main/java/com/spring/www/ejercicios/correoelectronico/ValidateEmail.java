package com.spring.www.ejercicios.correoelectronico;

public class ValidateEmail {

    public boolean executeValidateEmail(String email) {

        if (email == null || email.trim().isEmpty()) {
            return false;
        }

        return email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }
}
