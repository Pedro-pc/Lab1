package ru.mirea.lab1;
import java.util.Scanner;
public class Task2 {

    static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Quantos numeros queres digitar: ");
        int numeros = input.nextInt();
        int quantidade = 0;
        int[] numSel = new int[numeros];
        int soma = 0;
        int i = 0;
        do{
            System.out.println("Digite os números do teu array:");
            numSel[quantidade] = input.nextInt();
            quantidade++;
        }while(quantidade<numeros);

        while (i<quantidade){
            soma = soma+numSel[i];
            i++;
        }
        System.out.println("SOMA: " + soma);

        // 3. Encontrar o maior e o menor número
        int max = numSel[0];
        int min = numSel[0];
        i = 0;
        while (i < quantidade) {

            if (numSel[i] > max) {
                max = numSel[i];
            }

            if (numSel[i] < min) {
                min = numSel[i];
            }

            i++;
        }
        // 4. Mostrar os resultados
        System.out.println("Soma: " + soma);
        System.out.println("Maior numero: " + max);
        System.out.println("Menor numero: " + min);
    }
}


