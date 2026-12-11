package org.project.service;

import org.project.enums.StatusEstacao;
import org.project.enums.StatusLeitura;
import org.project.enums.TipoProblemaArquivo;
import org.project.enums.TipoProblemaLeitura;
import org.project.model.Estacao;
import org.project.model.Leitura;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.stream.Stream;

public class LeitorArquivos {

    public ArrayList<Estacao> lerDados(String urlPastaPrincipal) {
        if (urlPastaPrincipal == null || urlPastaPrincipal.isBlank()) {
            throw new IllegalArgumentException("Erro: caminho de pasta principal nulo ou vazio");
        }

        ArrayList<Estacao> estacoes = new ArrayList<>();

        Path pasta = Paths.get(urlPastaPrincipal);
        if (Files.notExists(pasta) || !Files.isDirectory(pasta)) {
            throw new IllegalArgumentException("Erro: caminho de pasta principal não existe ou não é uma pasta");
        }

        Stream<Path> fluxo = null;
        ArrayList<Path> arquivos = new ArrayList<>();

        try {
            fluxo = Files.list(pasta);
            fluxo.forEach(subpastaEstacao -> {
                //Garante que vai ler apenas pastas de estacoes
                if (subpastaEstacao.getFileName().toString().contains("EST-")){
                    estacoes.add(getEstacao(subpastaEstacao));
                }
            });

        } catch (IOException e) {
            System.err.println("Erro ao acessar a pasta: " + e.getMessage());
        } finally {
            if (fluxo != null) {
                fluxo.close();
            }
        }
        return estacoes;
    }


    private Estacao getEstacao(Path pasta) {
        Path arquivoInfo = Paths.get(pasta.toAbsolutePath() + "/info.txt");
        ArrayList<Leitura> leituras = new ArrayList<>();
        Estacao novaEstacao = new Estacao(pasta.getFileName().toString());
        try {
            if (arquivoInfo.toFile().exists()) {
                BufferedReader br = Files.newBufferedReader(arquivoInfo, StandardCharsets.UTF_8);
                String linha;

                while ((linha = br.readLine()) != null) {
                    if (linha.contains("nome=")) {
                        novaEstacao.setNome(linha.split("=")[1]);
                    } else if (linha.contains("cidade=")) {
                        novaEstacao.setCidade(linha.split("=")[1]);
                    } else if (linha.contains("situacao=")) {
                        novaEstacao.setStatus(StatusEstacao.valueOf(linha.split("=")[1]));
                    }
                }
            } else {
                novaEstacao.addProblema(TipoProblemaArquivo.ARQUIVO_INFO_AUSENTE);
            }

            return incluirLeituras(pasta, novaEstacao);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private Estacao incluirLeituras(Path pasta, Estacao estacao) {
        Path arquivoLeituras = Paths.get(pasta.toAbsolutePath() + "/leituras.csv");
        ArrayList<Leitura> leituras = new ArrayList<>();
        try {
            if (arquivoLeituras.toFile().exists()) {
                BufferedReader br = Files.newBufferedReader(arquivoLeituras, StandardCharsets.UTF_8);
                String linha;
                int numLinha = 1;

                GeradorLeitura geradorLeitura = new GeradorLeitura();

                while ((linha = br.readLine()) != null) {
                    if (numLinha == 1) {
                        numLinha++;
                        continue;
                    }

                    Leitura novaLeitura = geradorLeitura.createLeitura(numLinha, linha);

                    //Verifica se tem leitura com o mesmo horário
                    if (novaLeitura.getDataHora() != null) {
                        if (!isHorarioUnico(leituras, novaLeitura)) {
                            novaLeitura.addProblema(new Leitura.ProblemaLeitura(TipoProblemaLeitura.HORARIO_REPETIDO, "Horário repetido"));
                            novaLeitura.setStatus(StatusLeitura.INVALIDA);
                        }
                    }

                    leituras.add(novaLeitura);
                    numLinha++;
                }

                if (leituras.isEmpty()) {
                    estacao.addProblema(TipoProblemaArquivo.ARQUIVO_LEITURAS_VAZIO);
                    return estacao;
                }

                estacao.setLeituras(leituras);
            } else {
                estacao.addProblema(TipoProblemaArquivo.ARQUIVO_LEITURAS_AUSENTE);
            }

            return estacao;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private boolean isHorarioUnico(ArrayList<Leitura> leituras, Leitura leitura) {
        if (leituras == null || leituras.isEmpty() || leitura == null) return true;

        for (Leitura l : leituras) {
            if (leitura.getDataHora() != null && l.getDataHora() != null) {

                if (l.getDataHora().equals(leitura.getDataHora())) {
                    return false;
                }
            }
        }
        return true;
    }

}
