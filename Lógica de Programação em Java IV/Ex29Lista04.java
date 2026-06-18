/*
. HARD - Escreva um programa que conte de 100 a 999 (inclusive) e exiba, um por
linha, o produto dos três dıgitos dos números.
a. 

Desafio 1 - Faça seu programa dar uma pausa a cada 20 linhas para que
seja possível ver todos os números pouco a pouco. Solicite que seja
pressionada alguma tecla para ver a próxima sequência de números.Por
    exemplo, inicialmente o programa irá exibir:
    100 (1*0*0)
    101 (1*0*1)
    102 (1*0*2)
    (...)
    110 (1*1*0)
    111 (1*1*1)
    112 (1*1*2)
    999 (9*9*9) = 729

*/

import java.util.Scanner;

public class Ex29Lista04 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int centena, dezena, unidade;
        int contadorLinhas = 0;

        /**
         * Centena -> Dividimos o número por 100. Como é uma divisão de inteiros, o Java joga as dezenas e unidades fora. Ex: 123 / 100 = 1.
         * Dezena -> Primeiro tiramos a centena pegando o resto por 100 (123 % 100 = 23). Depois, dividimos o resultado por 10 para jogar a unidade fora (23 / 10 = 2).
         * Unidade -> É simplesmente o resto da divisão por 10. Ex: 123 % 10 = 3.
         */
        for (int numero = 100; numero <= 999; numero++) {
            centena = numero / 100;
            dezena = (numero % 100) / 10;
            unidade = numero % 10;

            // Calculando o produto
            int produto = centena * dezena * unidade;

            // Exibição
            // Formato Exigido --> 123 (1*2*3) = 6
            System.out.println(numero + " " + (unidade + "*" + dezena + "*" + centena) + "=" + produto);
            contadorLinhas++;

            // Desafio 1: Lógica de Pausa a Cada 20 Linhas
            if(contadorLinhas == 20){
                System.out.println("\n[PAUSA] Pressione Entrer para ver os Próximos Números");
                in.nextLine(); // // O programa fica "travado" aqui aguardando a tecla do usuário

                contadorLinhas = 0;
            }
        }

        System.out.println("Encerrando...");
        in.close();
    }
}
