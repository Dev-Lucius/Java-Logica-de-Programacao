// Crie um programa para informar quais e quantas notas são necessárias para
// entregar o mínimo de cédulas para um determinado valor informado pelo usuário
// considerando notas de R$ 100, R$ 50, R$ 10 e R$ 5 e R$ 1. Seu programa deve
// mostrar apenas as notas utilizadas. Por exemplo, ao solicitar R$18, o programa deve
// informar apenas a seguinte informação (note que não foram exibidas informações
// sobre as demais cédulas):
// 1 nota(s) de R$ 10.
// 1 nota(s) de R$ 5.
// 3 nota(s) de R$ 1.
// O programa deve ficar perguntando qual o próximo valor a ser sacado até que seja
// informado o número 0.

import java.util.Scanner;

public class Ex28Lista04 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int valor;

        int notas100;
        int notas50;
        int notas10;
        int notas5;
        int notas1;

        System.out.println("Insira um valor da sua Escolha: ");
        valor = in.nextInt();

        while (valor > 0) {
            
            // Lógica das Divisões!
            // 1° Descobrimos quantas notas Cabem no valor
            // 2° Usando o Operador de Resto (%) atualizamos o valor apenas com o que sobrou!

            notas100 = valor / 100;
            valor = valor % 100;

            notas50 = valor / 50;
            valor = valor % 50;

            notas10 = valor / 10;
            valor = valor % 10;

            notas5 = valor / 5;
            valor = valor % 5;

            notas1 = valor / 1;
            valor = valor % 1;

            // Exibindo os resultados
            System.out.println("\n--- CÉDULAS ENTREGUES ---");
            
            if(notas100 > 0){
                System.out.println(notas100 + " nota(s) de R$ 100.");
            }

            if(notas50 > 0){
                System.out.println(notas50 + " nota(s) de R$ 50.");
            }

            if(notas10 > 0){
                System.out.println(notas10 + " nota(s) de R$ 10.");
            }

            if(notas5 > 0){
                System.out.println(notas5 + " nota(s) de R$ 5.");
            }

            if(notas1 > 0){
                System.out.println(notas1 + " nota(s) de R$ 1.");
            }
            System.out.println("-----------------------------------------\n");

            System.out.println("Insira outro valor da sua Escolha: ");
            valor = in.nextInt();
            if(valor == 0){
                System.out.println("encerrando...");
                break;
            }
        }

        in.close();
    }
}
