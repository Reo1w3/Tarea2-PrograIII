package com.mycompany.tarea2;

public class Calculadora {
    private static Calculadora calculadora;

    private Calculadora() {
    }

    public static Calculadora getInstancia() {
        if (calculadora == null) {
            calculadora = new Calculadora();
        }
        return calculadora;
    }

    public double sumar(double num1, double num2) {
        return num1 + num2;
    }

    public double restar(double num1, double num2) {
        return num1 - num2;
    }

    public double multiplicar(double num1, double num2) {
        return num1 * num2;
    }

    public double dividir(double num1, double num2) {
        if (num2 == 0)
            throw new ArithmeticException("No se puede dividir entre 0");
        return num1 / num2;
    }

}
