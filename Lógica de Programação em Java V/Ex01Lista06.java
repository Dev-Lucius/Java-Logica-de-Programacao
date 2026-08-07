// Fazer um programa para ler os dados (matrícula, idade, sexo, altura e
// concursado [S/N]) de váriosfuncionários de uma empresa. O último tem a
// matrícula igual a zero e não entra nos cálculos. Calcular e mostrar:
// a) o número de funcionárias concursadas;
// b) o número de funcionários (somente homens);
// c) a maior idade dos homens concursados;
// d) a quantidade de mulheres com mais de 30 anos sem concurso;
// e) a quantidade de concursados(as);
// f) a média das alturas dos homens com menos de 40 anos

import java.util.Scanner;

public class Ex01Lista06{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);

        // Variável de Análise
        int concursadas = 0;
        int totalFuncionarios = 0;
        int maiorIdadeMasculina = 0;
        int mulheresMais30SemConcurso = 0;
        int totalConcursados = 0;
        int mediaHomensAltura;

        // Calcula para media
        int somatorioAlturasMasculinas = 0;
        int totalHomens = 0;

        // Variável de Leitura
        int matricula = 0;
        int idade;
        String sexo;
        int altura;
        char concursado;

        System.out.println("Bem-Vindo !");
        while(true){
            System.out.println("Informe seu Número de Matrícula");
            matricula = in.nextInt();

            if(matricula == 0){
                System.out.println("Encerrando...");
                break;
            }

            totalFuncionarios++;
            System.out.println("Informe seu Sexo");
            sexo = in.next();

            if(sexo.equalsIgnoreCase("Masculino")){
                totalHomens++;
                System.out.println("Informe sua Idade");
                idade = in.nextInt();

                if(idade > maiorIdadeMasculina){
                    maiorIdadeMasculina = idade;
                }

                System.out.println("Informe sua Altura");
                altura = in.nextInt();

                somatorioAlturasMasculinas = somatorioAlturasMasculinas + altura;

                System.out.println("Você é Concursado?");
                concursado = in.next().charAt(0);

                if(concursado == 's' || concursado == 'S'){
                    totalConcursados++;
                } 
            }

            if(sexo.equalsIgnoreCase("Feminino")){
                System.out.println("Informe sua Idade");
                idade = in.nextInt();

                System.out.println("Você é Concursado?");
                concursado = in.next().charAt(0);

                if((concursado == 's') || (concursado == 'S')){
                    totalConcursados++;
                    concursadas++;

                    if(idade >= 30){
                        mulheresMais30SemConcurso++;
                    }
                }
            }
        }

        mediaHomensAltura = somatorioAlturasMasculinas / totalHomens;

        System.out.println("Resultados");
        System.out.println("Total de Colaboradores = " + totalFuncionarios);
        System.out.println("Maior Idade Masculina = " + maiorIdadeMasculina);
        System.out.println("Média Altura Masculina = " + mediaHomensAltura);
        System.out.println("Total de Concursados = " + totalConcursados);
        System.out.println("Mulheres c/ Mais de 30 Anos e Concursadas = " + mulheresMais30SemConcurso);
        System.out.println("Mulheres Concursadas = " + concursadas);
        
    } 
}