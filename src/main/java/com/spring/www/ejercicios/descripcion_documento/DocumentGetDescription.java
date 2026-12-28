package com.spring.www.ejercicios.descripcion_documento;

public class DocumentGetDescription {

    public String executeDocumentGetDescription(String code) {
        if (code == null) {
            return "UNKNOWN";
        }

        switch (code) {
            case "1":
                return "NIE";
            case "2":
                return "NIF";
            case "3":
                return "RFC";
            case "4":
                return "CURP";
            default:
                return "UNKNOWN";
        }
    }

}
