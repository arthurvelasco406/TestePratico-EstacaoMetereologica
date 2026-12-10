package org.project.service;

import com.sun.management.UnixOperatingSystemMXBean;
import org.project.enums.StatusLeitura;
import org.project.enums.TipoProblemaLeitura;
import org.project.model.Leitura;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class GeradorLeitura {

    public Leitura createLeitura(int numLinha, String linhaDeDados) {
        if (linhaDeDados == null || linhaDeDados.isBlank()) {
            throw new IllegalArgumentException("Erro: parâmetro linha de leitura [" + linhaDeDados + "] invalida para gerar objeto.");
        }
        if (numLinha < 2) {
            throw new IllegalArgumentException("Erro: Número de linha [" + numLinha + "] inválido para criar uma leitura.");
        }

        try {
            Leitura novaLeitura = new Leitura(numLinha);
            novaLeitura = validarDados(novaLeitura, linhaDeDados);

            if (novaLeitura.getProblemas().size() > 0) {
                novaLeitura.setStatus(StatusLeitura.INVALIDA);
            } else {
                novaLeitura.setStatus(StatusLeitura.VALIDA);
            }

            return novaLeitura;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Leitura validarDados(Leitura leitura, String dados) {
        if (leitura == null) {
            throw new IllegalArgumentException("Erro: Parâmetro leitura nula para gerar objeto.");
        }
        if (dados == null || dados.isBlank()) {
            throw new IllegalArgumentException("Erro: parâmetro dados [" + dados + "] invalido para gerar objeto.");
        }

        leitura = validarFormato(leitura, dados);
        leitura = validarNumeros(leitura, dados);

        return leitura;
    }

    private Leitura validarFormato(Leitura leitura, String dados) {
        boolean formatoValido = dados.matches("^\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}(?:;[^;]*){3}$");
        String descricaoProblema = "A linha não tem exatamente 4 campos separados por ponto e vírgula e/ou a data e hora não está no formato AAAA-MM-DDTHH:MM";

        if (!formatoValido) {
            leitura.addProblema(new Leitura.ProblemaLeitura(TipoProblemaLeitura.FORMATO_INVALIDO, descricaoProblema));
            return leitura;
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");
        String[] partes = dados.split(";", -1);
        LocalDateTime dataHora = LocalDateTime.parse(partes[0], formatter);
        leitura.setDataHora(dataHora);

        return leitura;
    }

    private Leitura validarNumeros(Leitura leitura, String dados) {
        boolean numerosValidos = dados.matches("^[^;]*;-?\\d{1,3}(?:\\.\\d)?;-?\\d{1,3}\\.\\d;\\d+\\.\\d$");
        String descricaoProblema = "Temperatura, umidade e chuva não estam separados por ponto e vírgula e/ou não seguem o formato de número com uma casa decimal separado por ponto";

        if (!numerosValidos) {
            leitura.addProblema(new Leitura.ProblemaLeitura(TipoProblemaLeitura.FORMATO_INVALIDO, descricaoProblema));
            return leitura;
        }

        String[] partes = dados.split(";", -1);

        if (partes.length >= 2) {
        }
        leitura = validarTemperatura(leitura, partes[1]);
        leitura = validarUmidade(leitura, partes[2]);
        leitura = validarChuva(leitura, partes[3]);

        return leitura;
    }

    private Leitura validarTemperatura(Leitura leitura, String temperatura) {
        boolean tempValida = temperatura.matches("^(?:-999|-?\\d+\\.\\d)$");
        String descricaoProblema = "Temperatura não segue o formato de número com uma casa decimal separado por ponto ou valor -999 para campo vazio";

        if (!tempValida) {
            leitura.addProblema(new Leitura.ProblemaLeitura(TipoProblemaLeitura.FORMATO_INVALIDO, descricaoProblema));
            return leitura;
        }

        double temp = Double.parseDouble(temperatura);

        if (temp == -999.0) {
            leitura.addProblema(new Leitura.ProblemaLeitura(TipoProblemaLeitura.VALOR_AUSENTE, "Valor de temperatura ausente. O sensor não fez a medição"));
            return leitura;
        }

        if (temp < -40.0 || temp > 50.0) {
            leitura.addProblema(new Leitura.ProblemaLeitura(TipoProblemaLeitura.TEMP_FORA_FAIXA, "Valor de temperatura fora da faixa de -40ºC e 50 ºC"));
            return leitura;
        }

        leitura.setTemperaturaC(temp);
        return leitura;
    }

    private Leitura validarUmidade(Leitura leitura, String umidade) {
        boolean umidadeValida = umidade.matches("^-?\\d+\\.\\d$");
        String descricaoProblema = "Umidade não segue o formato de número com uma casa decimal separado por ponto";

        if (!umidadeValida) {
            leitura.addProblema(new Leitura.ProblemaLeitura(TipoProblemaLeitura.FORMATO_INVALIDO, descricaoProblema));
            return leitura;
        }

        double umi = Double.parseDouble(umidade);

        if (umi < 0.0 || umi > 100.0) {
            leitura.addProblema(new Leitura.ProblemaLeitura(TipoProblemaLeitura.UMIDADE_FORA_FAIXA, "Valor de umidade fora da faixa de 0% e 100%"));
            return leitura;
        }

        leitura.setUmidade(umi);
        return leitura;
    }

    private Leitura validarChuva(Leitura leitura, String chuva) {
        boolean chuvaValida = chuva.matches("^-?\\d+\\.\\d$");
        String descricaoProblema = "Chuva não segue o formato de número com uma casa decimal separado por ponto";

        if (!chuvaValida) {
            leitura.addProblema(new Leitura.ProblemaLeitura(TipoProblemaLeitura.FORMATO_INVALIDO, descricaoProblema));
            return leitura;
        }

        double chu = Double.parseDouble(chuva);

        if (chu < 0.0) {
            leitura.addProblema(new Leitura.ProblemaLeitura(TipoProblemaLeitura.CHUVA_NEGATIVA, "Valor de chuva negativa"));
            return leitura;
        }

        leitura.setChuvaMm(chu);
        return leitura;
    }

}
