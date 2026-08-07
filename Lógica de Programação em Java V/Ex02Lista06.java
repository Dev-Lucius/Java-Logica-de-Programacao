/*
    Solicitar um número inteiro positivo ao usuário, validando a entrada de dados
    (informando se ele estiver errado e repetindo a solicitação até que esteja correto).
    Após o programa deve informar todos os números pares existentes entre 1 e o
    número fornecido pelo usuário. ao final ele pergunte ao usuário se ele deseja
    informar um outro número. Caso positivo, o programa deve ser repetido.

    Exemplo:
    Digite um número inteiro positivo: -8 Valor incorreto!
    Digite um número inteiro positivo: 8 Numero digitado: 8
    Números inteiros pares entre 1 e 8: 2, 4, 6
    Você deseja repetir? Não
*/

import java.util.Scanner;

public class Ex02Lista06 {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);

        int numero;
        String escolha;
        
        while(true){
            System.out.println("Digite um Número Inteiro Positivo: ");
            numero = in.nextInt();

            if(numero <= 0){
                System.out.println("Valor Incorreto!");
            } else {
                System.out.println("Números Inteiros Pares Entre 1 e " + numero);
                for(int i = 1; i <= numero; i++) System.out.print(i + " ");
                
                System.out.println("\nVocê Deseja Repetir?");
                escolha = in.next();

                if(escolha.equalsIgnoreCase("nao")){
                    break;
                }

                if(escolha.equalsIgnoreCase("sim")){
                    continue;
                }
            }
        }
    }
}
