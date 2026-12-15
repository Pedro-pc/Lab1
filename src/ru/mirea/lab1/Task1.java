package ru.mirea.lab1;

public class Task1 {

    public  static void main(String[] args){

        int[] number = {10, 20, 40, 30, 50, 60, 10, 5, 8};
        int soma = 0;

        for(int i = 0; i < number.length; i++){

            soma = soma + number[i];
        }
        double media = (double)soma/ number.length;
        System.out.println("Сумма:" + soma);
        System.out.println("Среднее арифметическое: " + media);
    }

}
