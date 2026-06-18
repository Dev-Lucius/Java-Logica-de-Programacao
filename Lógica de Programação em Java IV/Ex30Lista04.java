/*
HARD - Faça um programa que mostre os n termos da Série a seguir:
    S = 1/1! + 2/3! + 3/5! + 4/7! + 5/9! + ... + n/m!.
Imprima no final a soma da série. O fatorial é calculado da seguinte maneira:
    5! = 5 * 4 * 3 * 2 * 1
    9! = 9 * 8 * 7 * 6 * 5 * 4 * 3 * 2 * 1
*/

import java.util.Scanner;

public class Ex30Lista04 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int numerador, denominador; 
        double somaSerie = 0.0;

        System.out.println("Insira o valor para o N termos da Série");
        int n = in.nextInt();

        // Laço principal: roda "n" vezes, uma para cada termo da série
        for(int i = 1; i <= n; i++){
            
            numerador = i;
            denominador = (2 * i) - 1; // Gera sempre um Número ímpar
            long fatorial = 1;  

            // Lógica do Fatorial
            // Ex ... 5! = 5 * 4 * 3 * 2 * 1 
            // Laço Segundário que calcula o Fatorial a partir do denominador atual
            for(int j = 1; j <= denominador; j++){
                fatorial = fatorial * j;
            }

            // Exibindo o Termo Atual
            // Útil para acompanhar o cálculo
            System.out.printf("Termo %d: %d / %d! (que é %d)%n", i, numerador, denominador, fatorial);

            // (double) --> força o Java a fazer uma divisão decimal, e não inteira.
            somaSerie = somaSerie + ((double) numerador / fatorial);
        }

        System.out.printf("%nResultado da Série = %.4f%n", somaSerie);
        in.close();
    }
}
