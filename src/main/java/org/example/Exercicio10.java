package org.example;

public class Exercicio10 {

    public static void main(String[] args) {

        int [] numeros = {3, 5, 7, 9, 11, 14};

        // Usando for
        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i]);
        }

        // Usando for-each
        for (int numero : numeros){
            System.out.println(numero);
        }
    }
}
