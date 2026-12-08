package modelo;

import excepciones.DatoInvalidoException;

// Revisión de textos que usan varias clases (así no repetimos código).
public class Validacion {

    // El texto no puede estar vacío ni tener ; o | (son los separadores del archivo de datos).
    public static String textoSeguro(String campo, String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new DatoInvalidoException(campo + " no puede estar vacío");
        }
        if (valor.contains(";") || valor.contains("|")) {
            throw new DatoInvalidoException(campo + " no puede contener los caracteres ; ni |");
        }
        return valor.trim();
    }
}
