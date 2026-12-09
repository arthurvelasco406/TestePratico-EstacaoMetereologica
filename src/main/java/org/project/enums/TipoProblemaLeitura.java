package org.project.enums;

import java.util.ArrayList;

public enum TipoProblemaLeitura {
    FORMATO_INVALIDO("Formato inválido"),
    VALOR_AUSENTE("Valor ausente"),
    TEMP_FORA_FAIXA("Temperatura fora da faixa"),
    UMIDADE_FORA_FAIXA("Umidade fora da fixa"),
    CHUVA_NEGATIVA("Chuva negativa"),
    HORARIO_REPETIDO("Horário repetido");

    private String descricao;

    TipoProblemaLeitura(String descricao) {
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
