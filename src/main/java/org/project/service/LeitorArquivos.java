package org.project.service;

import org.project.enums.StatusEstacao;
import org.project.enums.TipoProblemaArquivo;
import org.project.model.Estacao;
import org.project.model.Leitura;

import java.io.BufferedReader;
import java.io.File;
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
                System.out.println(subpastaEstacao.getFileName());
//                File info = Paths.get(subpastaEstacao.toAbsolutePath()+"/info.txt").toFile();
//                File leituras = Paths.get(subpastaEstacao.toAbsolutePath()+"/leituras.csv").toFile();
//                System.out.println("arquivo:"+info.);

                getEstacao(subpastaEstacao);
            });


            System.out.println(arquivos);

//            System.out.println("=== " + arquivo.getFileName() + " ===");
//
//            BufferedReader br = Files.newBufferedReader(arquivo, StandardCharsets.UTF_8);
//            String linha;
//            while ((linha = br.readLine()) != null) {
//                System.out.println(linha);
//            }
        } catch (IOException e) {
            System.err.println("Erro ao acessar a pasta: " + e.getMessage());
        } finally {
//            if (br != null) {
//                br.close();
//            }
            if (fluxo != null) {
                fluxo.close();
            }
        }
        return estacoes;
    }


    private Estacao getEstacao(Path pasta){
        Path info = Paths.get(pasta.toAbsolutePath()+"/info.txt");
        ArrayList<Leitura> leituras = new ArrayList<>();
        Estacao novaEstacao = new Estacao(pasta.getFileName().toString());
        try {
            if (info.toFile().exists()){
                BufferedReader br = Files.newBufferedReader(info, StandardCharsets.UTF_8);
                String linha;
                int numLinha = 1;

                while ((linha = br.readLine()) != null){
                    if (linha.contains("nome=")) {
                        novaEstacao.setNome(linha.split("=")[1]);
                    }
                    else if (linha.contains("cidade=")) {
                        novaEstacao.setCidade(linha.split("=")[1]);
                    }
                    else if (linha.contains("situacao=")) {
                        novaEstacao.setStatus(StatusEstacao.valueOf(linha.split("=")[1]));
                    }
                    System.out.println(linha);
                    numLinha++;
                }

                leituras = getLeituras(pasta);
            }
            else {
                novaEstacao.addProblema(TipoProblemaArquivo.ARQUIVO_INFO_AUSENTE);
            }

            return novaEstacao;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private ArrayList<Leitura> getLeituras(Path pasta){
        //Aqui é onde se lê as linhas do arquivo e usa o GeradorLeitura
        return null;
    }

    public File getArquivoLeituras() {
        return null;
    }

    public File getArquivoInfo() {
        return null;
    }

}
