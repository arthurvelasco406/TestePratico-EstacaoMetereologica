package org.project;

import org.project.service.LeitorArquivos;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        LeitorArquivos leitor = new LeitorArquivos();

        leitor.lerDados("/home/usuario/Área de trabalho/teste-pratico-dados-estacoes/estacoes");

    }
}
