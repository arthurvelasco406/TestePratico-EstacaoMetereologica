package org.project;

import org.project.model.Estacao;
import org.project.model.Leitura;
import org.project.service.LeitorArquivos;

import java.util.ArrayList;

public class AcoesMenu {

    LeitorArquivos leitor = new LeitorArquivos();

    public void gerarResumoPorEstacao(String pastaPrincipal) {
        System.out.println("\n[Resumo por estação] Processando pasta: " + pastaPrincipal);

        ArrayList<Estacao> estacoes = leitor.lerDados(pastaPrincipal);

        System.out.println("\n\n================================");
        System.out.println("|      RESUMO POR ESTAÇÃO      |");
        System.out.println("================================");
        for (Estacao estacao : estacoes) {

            System.out.println("\n================================");
            System.out.println("Estação: " + estacao.getCodigo());

            if ((estacao.getNome() == null || estacao.getNome().isBlank()) && estacao.getStatus() == null){
                System.out.println("Nome: Estação sem arquivo info.txt");
                System.out.println("Situação: Estação sem arquivo info.txt");
            }
            else {
                System.out.println("Nome: " + estacao.getNome());
                System.out.println("Situação: " + estacao.getStatus());
            }

            ArrayList<Leitura> leiturasValidas = estacao.getLeiturasValidas();
            int qtdLeiturasValidas = leiturasValidas.size();

            if (qtdLeiturasValidas > 0) {
                double tempMedia = calculaTemperaturaMedia(leiturasValidas);
                double tempMax = getTemperaturaMax(leiturasValidas);
                double tempMin = getTemperaturaMin(leiturasValidas);
                double chuvaTotal = getChuvaTotal(leiturasValidas);

                System.out.println("-------");
                System.out.println("-> Total leituras: " + estacao.getLeituras().size());
                System.out.println("-> Leituras válidas: " + qtdLeiturasValidas);
                System.out.printf("-> Temperatura média (ºC): %.2f%n", tempMedia);
                System.out.println("-> Temperatura máxima (ºC): " + tempMax);
                System.out.println("-> Temperatura mínima (ºC): " + tempMin);
                System.out.printf("-> Chuva total (mm): %.2f%n", chuvaTotal);
            }
            else {
                System.out.println("-------");
                System.out.println("-> Leituras válidas: Estação sem leituras válidas!");
                System.out.println("-> Temperatura média (ºC): Estação sem leituras válidas!");
                System.out.println("-> Temperatura máxima (ºC): Estação sem leituras válidas!");
                System.out.println("-> Temperatura mínima (ºC): Estação sem leituras válidas!");
                System.out.println("-> Chuva total (mm): Estação sem leituras válidas!");
            }
        }
    }

    private double calculaTemperaturaMedia(ArrayList<Leitura> leituras) {
        if (leituras == null || leituras.isEmpty()) return 0;

        double tempSoma = 0;
        for (Leitura leitura : leituras) {
            tempSoma += leitura.getTemperaturaC();
        }

        return tempSoma / leituras.size();
    }

    private double getTemperaturaMax(ArrayList<Leitura> leituras) {
        if (leituras == null || leituras.isEmpty()) return 0;

        double tempMax = leituras.get(0).getTemperaturaC();
        for (Leitura leitura : leituras) {
            if (leitura.getTemperaturaC() > tempMax) {
                tempMax = leitura.getTemperaturaC();
            }
        }

        return tempMax;
    }

    private double getTemperaturaMin(ArrayList<Leitura> leituras) {
        if (leituras == null || leituras.isEmpty()) return 0;

        double tempMin = leituras.get(0).getTemperaturaC();
        for (Leitura leitura : leituras) {
            if (leitura.getTemperaturaC() < tempMin) {
                tempMin = leitura.getTemperaturaC();
            }
        }

        return tempMin;
    }

    private double getChuvaTotal(ArrayList<Leitura> leituras) {
        if (leituras == null || leituras.isEmpty()) return 0;

        double chuvaTotal = 0;
        for (Leitura leitura : leituras) {
            chuvaTotal += leitura.getChuvaMm();
        }

        return chuvaTotal;
    }

    public void gerarRelatorioProblemas(String pastaPrincipal) {
        System.out.println("[Relatório de problemas] Processando pasta: " + pastaPrincipal);
    }
}
