package ru.mirea.lab1;

public class Task5 {

    public static long factorial(int n){
        long resultado = 1;
        for (int i=1; i<=n; i++){

            resultado = resultado * i;
        }
        return resultado;
    }
    public static void main(String[] args) {

        int numero = 9;

        long resposta = factorial(numero);

        System.out.println("Factorial de " + numero + " = " + resposta);
    }
}

