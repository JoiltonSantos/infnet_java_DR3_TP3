package edu.infnet.java_DR3_TP3;

import java.util.Scanner;

public class JavaDr3Tp3Application {

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("1  - GET todas as entidades");
            System.out.println("2  - GET entidades por ID (1 a 8)");
            System.out.println("3  - GET entidade inexistente (ID 13)");
            System.out.println("4  - GET com parâmetros na URL");
            System.out.println("5  - POST criar entidade");
            System.out.println("6  - GET entidade criada (ID 11)");
            System.out.println("7  - POST atualizar entidade 10 + verificação");
            System.out.println("8  - PUT atualizar entidade 10");
            System.out.println("9  - DELETE entidade 9 + verificação");
            System.out.println("10 - DELETE inválido (entidade 2)");
            System.out.println("11 - OPTIONS");
            System.out.println("12 - Simple API (a até e)");
            System.out.println("0  - Sair");
            System.out.print("Opção: ");

            opcao = scanner.nextInt();

            switch (opcao) {
                case 1  -> Exercicio1.main(args);
                case 2  -> Exercicio2.main(args);
                case 3  -> Exercicio3.main(args);
                case 4  -> Exercicio4.main(args);
                case 5  -> Exercicio5.main(args);
                case 6  -> Exercicio6.main(args);
                case 7  -> Exercicio7.main(args);
                case 8  -> Exercicio8.main(args);
                case 9  -> Exercicio9.main(args);
                case 10 -> Exercicio10.main(args);
                case 11 -> Exercicio11.main(args);
                case 12 -> Exercicio12.main(args);
                case 0  -> System.out.println("Encerrando.");
                default -> System.out.println("Opção inválida.");
            }
        }

        scanner.close();
    }
}
