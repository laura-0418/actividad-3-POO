package Notas;

public class Notas {

    // Encapsulación: acceso privado, modificado vía setter
    private double[] listaNotas;

    public Notas() {
        listaNotas = new double[5];
    }

    // Setter para cargar notas desde la UI
    public void setNota(int indice, double valor) {
        if (indice < 0 || indice >= listaNotas.length) {
            throw new IndexOutOfBoundsException("Índice fuera de rango: " + indice);
        }
        listaNotas[indice] = valor;
    }

    // Promedio aritmético
    public double calcularPromedio() {
        double suma = 0;
        for (double nota : listaNotas) {
            suma += nota;
        }
        return suma / listaNotas.length;
    }

    // Desviación estándar poblacional (÷N), dado que las 5 notas son la población completa
    public double calcularDesviacion() {
        double prom = calcularPromedio();
        double suma = 0;
        for (double nota : listaNotas) {
            suma += Math.pow(nota - prom, 2);
        }
        return Math.sqrt(suma / listaNotas.length);
    }

    public double calcularMenor() {
        double menor = listaNotas[0];
        for (double nota : listaNotas) {
            if (nota < menor) menor = nota;
        }
        return menor;
    }

    public double calcularMayor() {
        double mayor = listaNotas[0];
        for (double nota : listaNotas) {
            if (nota > mayor) mayor = nota;
        }
        return mayor;
    }
}
