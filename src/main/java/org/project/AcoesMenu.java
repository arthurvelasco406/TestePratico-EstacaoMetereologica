package org.project;

import org.project.enums.TipoProblemaArquivo;
import org.project.enums.TipoProblemaLeitura;
import org.project.model.Estacao;
import org.project.model.Leitura;
import org.project.service.LeitorArquivos;

import java.util.ArrayList;
import java.util.Comparator;

public class AcoesMenu {

    LeitorArquivos leitor = new LeitorArquivos();

    public void gerarResumoPorEstacao(String pastaPrincipal) {
        ArrayList<Estacao> estacoes = leitor.lerDados(pastaPrincipal);

        if (estacoes.isEmpty()){
            System.out.println("\nOps... o caminho informado não contém pastas de estações. \nSelecione a opção 3 e infome um novo caminho");
            return;
        }

        estacoes.sort(Comparator.comparing(Estacao::getCodigo, String.CASE_INSENSITIVE_ORDER));

        System.out.println("\n\n================================");
        System.out.println("|      RESUMO POR ESTAÇÃO      |");
        System.out.println("================================");
        for (Estacao estacao : estacoes) {

            System.out.println("\n================================");
            System.out.println("Estação: " + estacao.getCodigo());

            if ((estacao.getNome() == null || estacao.getNome().isBlank()) && estacao.getStatus() == null) {
                System.out.println("Nome: Estação sem arquivo info.txt");
                System.out.println("Situação: Estação sem arquivo info.txt");
            } else {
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

                System.out.println();
                System.out.println("-> Total leituras: " + estacao.getLeituras().size());
                System.out.println("-> Leituras válidas: " + qtdLeiturasValidas);
                System.out.printf("-> Temperatura média (ºC): %.2f%n", tempMedia);
                System.out.println("-> Temperatura máxima (ºC): " + tempMax);
                System.out.println("-> Temperatura mínima (ºC): " + tempMin);
                System.out.printf("-> Chuva total (mm): %.2f%n", chuvaTotal);
            } else {
                System.out.println();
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
        ArrayList<Estacao> estacoes = leitor.lerDados(pastaPrincipal);

        if (estacoes.isEmpty()){
            System.out.println("Ops... o caminho informado não contém pastas de estações. \nSelecione a opção 3 e infome um novo caminho");
            return;
        }

        estacoes.sort(Comparator.comparing(Estacao::getCodigo, String.CASE_INSENSITIVE_ORDER));

        System.out.println("\n\n====================================");
        System.out.println("|      RELATÓRIO DE PROBLEMAS      |");
        System.out.println("====================================");

        int qtdArqInfoAusente = 0;
        int qtdArqLeitAusente = 0;
        int qtdArqLeitVazio = 0;
        int qtdFormInvalido = 0;
        int qtdValorAusente = 0;
        int qtdTempoForaFaixa = 0;
        int qtdUmidadeForaFaixa = 0;
        int qtdChuvaNegativa = 0;
        int qtdHorarioRepetido = 0;

        for (Estacao estacao : estacoes) {
            ArrayList<Leitura> leiturasInvalidas = estacao.getLeiturasInvalidas();

            System.out.println("\n==========================================");

            String nomeEstacao = estacao.getNome();
            if (nomeEstacao == null || nomeEstacao.isBlank()) {
                nomeEstacao = "[Arquivo info.txt não consta nome]";
            }

            System.out.println("Estação: " + estacao.getCodigo() + " - " + nomeEstacao);

            System.out.println("---- Problemas de arquivo");
            if (estacao.getProblemas().isEmpty()) {
                System.out.println("*** Nenhum problema com os arquivos da estação ***");
            } else {
                for (TipoProblemaArquivo problema : estacao.getProblemas()) {
                    String arquivoInfo = pastaPrincipal + "/" + estacao.getCodigo() + "/";

                    if (problema == TipoProblemaArquivo.ARQUIVO_INFO_AUSENTE) {
                        qtdArqInfoAusente++;
                        arquivoInfo += "info.txt";
                    } else if (problema == TipoProblemaArquivo.ARQUIVO_LEITURAS_AUSENTE) {
                        qtdArqLeitAusente++;
                        arquivoInfo += "leituras.csv";

                    } else if (problema == TipoProblemaArquivo.ARQUIVO_LEITURAS_VAZIO) {
                        qtdArqLeitVazio++;
                        arquivoInfo += "leituras.csv";
                    }

                    System.out.println("* Tipo: " + problema.getDescricao() + " - Arquivo: " + arquivoInfo);
                }
            }

            System.out.println("\n---- Problemas das leituras");
            if (leiturasInvalidas.isEmpty()) {
                System.out.println("*** Nenhum problema com as leituras dessa estação ***");
            } else {
                for (Leitura l : leiturasInvalidas) {
                    String arquivoLeituras = pastaPrincipal + "/" + estacao.getCodigo() + "/" + "leituras.csv";
                    for (Leitura.ProblemaLeitura problema : l.getProblemas()) {
                        if (problema.getTipo() == TipoProblemaLeitura.FORMATO_INVALIDO) qtdFormInvalido++;
                        else if (problema.getTipo() == TipoProblemaLeitura.VALOR_AUSENTE) qtdValorAusente++;
                        else if (problema.getTipo() == TipoProblemaLeitura.TEMP_FORA_FAIXA) qtdTempoForaFaixa++;
                        else if (problema.getTipo() == TipoProblemaLeitura.UMIDADE_FORA_FAIXA) qtdUmidadeForaFaixa++;
                        else if (problema.getTipo() == TipoProblemaLeitura.CHUVA_NEGATIVA) qtdChuvaNegativa++;
                        else if (problema.getTipo() == TipoProblemaLeitura.HORARIO_REPETIDO) qtdHorarioRepetido++;

                        System.out.println("* Linha: " + l.getNumLinha() + " - Tipo: " + problema.getTipo().getDescricao() + " - Arquivo: " + arquivoLeituras);
                    }
                }
            }
        }

        System.out.println("\n------------------------------------------");
        System.out.println(" TOTAL DE PROBLEMAS POR TIPO");
        System.out.println("------------------------------------------");

        System.out.println(" - " + TipoProblemaArquivo.ARQUIVO_INFO_AUSENTE.getDescricao() + ": " + qtdArqInfoAusente);
        System.out.println(" - " + TipoProblemaArquivo.ARQUIVO_LEITURAS_AUSENTE.getDescricao() + ": " + qtdArqLeitAusente);
        System.out.println(" - " + TipoProblemaArquivo.ARQUIVO_LEITURAS_VAZIO.getDescricao() + ": " + qtdArqLeitVazio);
        System.out.println(" - " + TipoProblemaLeitura.FORMATO_INVALIDO.getDescricao() + ": " + qtdFormInvalido);
        System.out.println(" - " + TipoProblemaLeitura.VALOR_AUSENTE.getDescricao() + ": " + qtdValorAusente);
        System.out.println(" - " + TipoProblemaLeitura.TEMP_FORA_FAIXA.getDescricao() + ": " + qtdTempoForaFaixa);
        System.out.println(" - " + TipoProblemaLeitura.UMIDADE_FORA_FAIXA.getDescricao() + ": " + qtdUmidadeForaFaixa);
        System.out.println(" - " + TipoProblemaLeitura.CHUVA_NEGATIVA.getDescricao() + ": " + qtdChuvaNegativa);
        System.out.println(" - " + TipoProblemaLeitura.HORARIO_REPETIDO.getDescricao() + ": " + qtdHorarioRepetido);

        int somaProblemas = qtdArqInfoAusente
                + qtdArqLeitAusente
                + qtdArqLeitVazio
                + qtdFormInvalido
                + qtdValorAusente
                + qtdTempoForaFaixa
                + qtdUmidadeForaFaixa
                + qtdChuvaNegativa
                + qtdHorarioRepetido;

        System.out.println("------------------------------------------");
        System.out.println("Total geral de problemas: " + somaProblemas);
    }
}
