// Faça um programa que receba um valor inteiro, e imprima na tela o dobro dele, ao
// lado da soma com seu antecessor. Faça isso consecutivamente, imprimindo sempre
// o dobro do valor que apareceu na tela e a soma com o antecessor, por N vezes. O
// valor de N é fornecido pelo usuário. Por exemplo: Recebe o valor inteiro 2, e N = 3,
// então imprime:
// Dobro = 4 Soma com Antecessor = 5
// Dobro = 8 Soma com Antecessor = 11
// Dobro = 16 Soma com Antecessor = 23
// Dobro = 32 Soma com Antecessor = 47
// O limite de execução é quando atingir o valor de N, ou quando o dobro ou a soma
// atingirem o valor inteiro de 100.000

import java.util.Scanner;

public class Ex27Lista04 {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);

        int valor;
        int dobro;
        int somaComAntecessor;
        int n;
        final int LIMITE = 100000;

        System.out.println("Insira um Valor Inteiro");
        valor = in.nextInt();

        System.out.println("Insira quantas 'n' Vezes Será realizado o Cálculo");
        n = in.nextInt();

        for (int i = 0; i <= n; i++) {
            dobro = valor * 2;
            somaComAntecessor = dobro + (valor - 1);

            if (dobro >= LIMITE || somaComAntecessor >= LIMITE) {
                break;
            }

            System.out.println("Dobro = " + dobro + " " + "Soma Com Antecessor = " + somaComAntecessor);

            // Atualizando as Variáveis
            valor = dobro;
        }
        in.close();
    }
}
