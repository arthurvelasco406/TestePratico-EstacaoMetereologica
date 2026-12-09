package org.project.enums;

import java.util.ArrayList;

public enum TipoProblemaArquivo {
    ARQUIVO_INFO_AUSENTE("Arquivo info.txt ausente"),
    ARQUIVO_LEITURAS_AUSENTE("Arquivo leituras.csv ausente"),
    ARQUIVO_LEITURAS_VAZIO("Arquivo leituras.csv vazio (somente cabecalho)");

    private String descricao;

    TipoProblemaArquivo(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public static ArrayList<String> getValores() {
        ArrayList<String> ret = new ArrayList<>();
        for (TipoProblemaLeitura tp : TipoProblemaLeitura.values()) {
            ret.add(tp.getDescricao());
        }
        return ret;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
