package org.project;

import org.project.service.LeitorArquivos;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {

//        /home/usuario/Área de trabalho/teste-pratico-dados-estacoes/estacoes
        AcoesMenu acoesMenu = new AcoesMenu();

        System.out.println("\n======= SISTEMA DE ANÁLISE DE ESTAÇÕES METEREOLÓGICAS =======");
        System.out.println("_____________________________________________________________");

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
                        acoesMenu.gerarResumoPorEstacao(pastaPrincipal);
                        break;
                    case 2:
                        acoesMenu.gerarRelatorioProblemas(pastaPrincipal);
                        break;

                    case 3:
                        pastaPrincipal = solicitarUrlPasta();
                        while (pastaPrincipal == null) {
                            pastaPrincipal = solicitarUrlPasta();
                        }
                        break;
                    default:
                        System.out.println("Opção inválida. Escolha dentre as opções mostradas no menu.");
                        break;
                }
            }
        } catch (Exception e) {
            System.out.println("Ops... ocorreu uma falha no sistema. Tente novamente.");
        }
    }

    private static void exibirMenu() {
        System.out.println("\n==========================");
        System.out.println("|          MENU          |");
        System.out.println("==========================");

        System.out.println("0 - Sair");
        System.out.println("1 - Resumo por estação");
        System.out.println("2 - Relatório de problemas");
        System.out.println("3 - Informar nova pasta de dados");
    }

    private static String solicitarUrlPasta() {
        System.out.print("Informe um caminho válido para a pasta principal com os dados das estações: ");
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


}
