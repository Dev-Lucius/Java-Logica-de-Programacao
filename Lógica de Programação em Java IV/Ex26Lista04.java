// Existem três candidatos a uma vaga no Senado. Feita a eleição, os votos são
// registrados em disco. O voto de cada eleitor foi codificado da seguinte forma:
// Deseja-se saber:

// - O número do candidato vencedor;
// - O número de votos em branco;
// - O número de votos nulos;
// - O número de eleitores que compareceram às urnas.

// Admite-se que não são possíveis empates. Então, construa um algoritmo em Java
// que execute esta tarefa, sabendo que o voto de cada eleitor é lido pelo Scanner. O
// voto finalizador tem código –1, e não deve ser computado.

import java.util.Scanner;

public class Ex26Lista04{
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int voto;

        int candidato_um = 0;
        int candidato_dois = 0;
        int candidato_tres = 0;

        int nulos = 0;
        int brancos = 0;

        System.out.println("Bem Vindo à Eleição no Senado");
        while(true){
            System.out.println("Qual será o Seu Voto?");
            System.out.println("1 - Candidato Um");
            System.out.println("2 - Candidato Dois");
            System.out.println("3 - Candidato Tres");
            System.out.println("4 - Voto em Branco");
            System.out.println("5 - Anular Voto");
            System.out.println("-1 - Encerrar Votação");
            voto = in.nextInt();

            if(voto == -1){
                System.out.println("Votação Encerrada");
                break;
            }

            if(voto == 1){
                candidato_um = candidato_um + 1;
            }

            if(voto == 2){
                candidato_dois = candidato_dois + 1;
            }

            if(voto == 3){
                candidato_tres = candidato_tres + 1;
            }

            if(voto == 4){
                brancos = brancos + 1;
            }

            if(voto == 5){
                nulos = nulos + 1;
            }
        }

        System.out.println("Resultados");
        System.out.println("Candidatos Um: " + candidato_um);
        System.out.println("Candidatos Dois: " + candidato_dois);
        System.out.println("Candidatos Tres: " + candidato_tres);
        System.out.println("Brancos: " + brancos);
        System.out.println("Nulos: " + nulos);

        in.close();
    }
}