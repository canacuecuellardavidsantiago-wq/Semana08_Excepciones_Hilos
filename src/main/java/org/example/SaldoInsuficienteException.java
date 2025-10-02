// src/main/java/org/example/SaldoInsuficienteException.java
package org.example;

public class SaldoInsuficienteException extends Exception {
    public SaldoInsuficienteException(String mensaje) {
        super(mensaje);
    }
}