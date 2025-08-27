package org.example;

import java.util.Arrays;

public class Array {
    public static void main(String[] args) {
        int[] numbers = {1,2,3,4,5,5,7,8,9,10};
        System.out.println("suma elementos en índice 0,1 -> " + (numbers[0] + numbers[1]));
        System.out.println("elementos de resta en índice 2,3 -> " + (numbers[2] - numbers[3]));
        System.out.println("elementos de multiplicación en el índice 4,5 -> " + (numbers[4] * numbers[5]));
        System.out.println("elementos de división en el índice 6,7 -> " + (numbers[6] / numbers[7]));
        System.out.println("módulo elementos en índice 8,9 -> " + (numbers[8] % numbers[9]));

        System.out.println(" ================ - Section Matrix - ================ ");

        for (int i = 0; i < numbers.length; i++) {
            if (i + 1 < numbers.length) {
                String value = numbers[i] > numbers[i + 1] ? "mayor" : numbers[i] < numbers[i + 1] ? "menor" : "igual";
                System.out.println("El numero: " + numbers[i] + " es " + value + "que: " + numbers[i + 1]);
            }
        }
    }
}
