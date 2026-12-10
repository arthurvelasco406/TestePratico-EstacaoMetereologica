package org.project.model;

import org.project.enums.StatusLeitura;
import org.project.enums.TipoProblemaLeitura;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Objects;

public class Leitura {
    private int numLinha;
    private ArrayList<ProblemaLeitura> problemas = new ArrayList<>();
    private StatusLeitura status;
    private LocalDateTime dataHora;
    private double temperaturaC;
    private double umidade;
    private double chuvaMm;

    public Leitura(int numLinha) {
        this.numLinha = numLinha;
    }

    public Leitura(int numLinha, LocalDateTime dataHora, double temperaturaC, double umidade, double chuvaMm) {
        setNumLinha(numLinha);
        setDataHora(dataHora);
        setTemperaturaC(temperaturaC);
        setUmidade(umidade);
        setChuvaMm(chuvaMm);
        status = StatusLeitura.VALIDA;
    }

    public void addProblema(ProblemaLeitura problema) {
        if (problema != null) {
            problemas.add(problema);
            setStatus(StatusLeitura.INVALIDA);
        }
    }

    public int getNumLinha() {
        return numLinha;
    }

    public StatusLeitura getStatus() {
        return status;
    }

    public ArrayList<ProblemaLeitura> getProblemas() {
        return problemas;
    }


    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public double getTemperaturaC() {
        return temperaturaC;
    }

    public double getUmidade() {
        return umidade;
    }

    public double getChuvaMm() {
        return chuvaMm;
    }

    public void setNumLinha(int numLinha) {
        this.numLinha = numLinha;
    }

    public void setProblemas(ArrayList<ProblemaLeitura> problemaLeituras) {
        this.problemas = problemaLeituras;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public void setTemperaturaC(double temperaturaC) {
        this.temperaturaC = temperaturaC;
    }

    public void setUmidade(double umidade) {
        this.umidade = umidade;
    }

    public void setChuvaMm(double chuvaMm) {
        this.chuvaMm = chuvaMm;
    }

    public void setStatus(StatusLeitura status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Leitura leitura = (Leitura) o;
        return numLinha == leitura.numLinha && Double.compare(temperaturaC, leitura.temperaturaC) == 0 && Double.compare(umidade, leitura.umidade) == 0 && Double.compare(chuvaMm, leitura.chuvaMm) == 0 && status == leitura.status && Objects.equals(dataHora, leitura.dataHora);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numLinha, status, dataHora, temperaturaC, umidade, chuvaMm);
    }

    @Override
    public String toString() {
        return "Leitura{" +
                "numLinha=" + numLinha +
                ", problemas=" + problemas +
                ", status=" + status +
                ", dataHora=" + dataHora +
                ", temperaturaC=" + temperaturaC +
                ", umidade=" + umidade +
                ", chuvaMm=" + chuvaMm +
                '}';
    }

    public static class ProblemaLeitura {
        private TipoProblemaLeitura tipo;
        private String descricao;

        public ProblemaLeitura(TipoProblemaLeitura tipo, String descricao) {
            this.tipo = tipo;
            this.descricao = descricao;
        }

        public TipoProblemaLeitura getTipo() {
            return tipo;
        }

        public String getDescricao() {
            return descricao;
        }
    }
}
