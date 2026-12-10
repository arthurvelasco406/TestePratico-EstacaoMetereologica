package org.project;

import org.project.service.LeitorArquivos;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

//        leitor.lerDados("/home/usuario/Área de trabalho/teste-pratico-dados-estacoes/estacoes");

        try {
            String pastaPrincipal = solicitarUrlPasta();
            while (pastaPrincipal == null) {
                pastaPrincipal = solicitarUrlPasta();
            }

            int opcao = -1;

            while (opcao != 0) {
                exibirMenu();
                opcao = solicitarOpcao();

                switch (opcao) {
                    case 0:
                        System.out.println("Encerrando o programa...");
                        break;
                    case 1:
                        gerarResumoPorEstacao(pastaPrincipal);
                        break;
                    case 2:
                        gerarRelatorioProblemas(pastaPrincipal);
                        break;
                    default:
                        System.out.println("Opção inválida. Escolha dentre as opções mostradas no menu.");
                        break;
                }
            }
        } catch (Exception e) {
            System.out.println("Ops... ocorreu uma falha no sistema.");
            throw new RuntimeException(e);
        }
    }

    private static void exibirMenu() {
        System.out.println("\n==========================");
        System.out.println("0 - Sair");
        System.out.println("1 - Resumo por estação");
        System.out.println("2 - Relatório de problemas");
    }

    private static String solicitarUrlPasta() {
        System.out.print("Informe o caminho da pasta principal: ");
        Scanner scanner = new Scanner(System.in);
        String entrada = scanner.nextLine().trim();

        Path caminho = Paths.get(entrada);

        if (Files.exists(caminho) && Files.isDirectory(caminho)) {
            System.out.println("\nPasta válida!\n");
            return entrada;
        }

        return null;
    }

    private static int solicitarOpcao() {
        while (true) {
            System.out.print("Escolha uma opção: ");
            Scanner scanner = new Scanner(System.in);
            String entrada = scanner.nextLine().trim();

            try {
                int opcao = Integer.parseInt(entrada);
                return opcao;

            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite apenas um número inteiro.");
            }
        }
    }

    private static void gerarResumoPorEstacao(String pastaPrincipal) {
        System.out.println("[Resumo por estação] Processando pasta: " + pastaPrincipal);
    }

    private static void gerarRelatorioProblemas(String pastaPrincipal) {
        System.out.println("[Relatório de problemas] Processando pasta: " + pastaPrincipal);
    }
}
