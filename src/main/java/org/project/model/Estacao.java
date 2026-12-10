package org.project.model;

import org.project.enums.StatusEstacao;
import org.project.enums.StatusLeitura;
import org.project.enums.TipoProblemaArquivo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Estacao {
    private String codigo;
    private String nome;
    private String cidade;
    private StatusEstacao status;
    private ArrayList<Leitura> leituras;

    private ArrayList<TipoProblemaArquivo> problemas = new ArrayList<>();

    public Estacao(String codigo, String nome, String cidade, StatusEstacao status, ArrayList<Leitura> leituras) {
        this.codigo = codigo;
        this.nome = nome;
        this.cidade = cidade;
        this.status = status;
        this.leituras = leituras;
    }

    public Estacao(String codigo, String nome, String cidade, StatusEstacao status) {
        this.codigo = codigo;
        this.nome = nome;
        this.cidade = cidade;
        this.status = status;
    }

    public Estacao(String codigo) {
        this.codigo = codigo;
    }

    public void addLeitura(Leitura leitura) {
        if (leitura == null) {
            throw new IllegalArgumentException("Erro: parâmetro leitura não pode ser nulo para adicionar nas leituras de uma estacao.");
        }

        leituras.add(leitura);
    }

    public void addProblema(TipoProblemaArquivo problema) {
        if (problema != null) {
            problemas.add(problema);
        }
    }

    public ArrayList<Leitura> getLeiturasValidas() {
        if (leituras == null) {
            return new ArrayList<>();
        }

        List<Leitura> list = leituras.stream()
                .filter(leituras -> leituras.getStatus() == StatusLeitura.VALIDA)
                .toList();

        return new ArrayList<>(list);
    }

    public ArrayList<Leitura> getLeiturasInvalidas() {
        if (leituras == null) {
            return new ArrayList<>();
        }

        List<Leitura> list = leituras.stream()
                .filter(leituras -> leituras.getStatus() == StatusLeitura.INVALIDA)
                .toList();

        return new ArrayList<>(list);
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public String getCidade() {
        return cidade;
    }

    public StatusEstacao getStatus() {
        return status;
    }

    public ArrayList<Leitura> getLeituras() {
        return leituras;
    }

    public ArrayList<TipoProblemaArquivo> getProblemas() {
        return problemas;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public void setStatus(StatusEstacao status) {
        this.status = status;
    }

    public void setLeituras(ArrayList<Leitura> leituras) {
        this.leituras = leituras;
    }

    public void setProblemas(ArrayList<TipoProblemaArquivo> problemas) {
        this.problemas = problemas;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Estacao estacao = (Estacao) o;
        return Objects.equals(nome, estacao.nome) && Objects.equals(cidade, estacao.cidade) && status == estacao.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, cidade, status);
    }

    @Override
    public String toString() {
        return "Estacao{" +
                "nome='" + nome + '\'' +
                ", cidade='" + cidade + '\'' +
                ", status=" + status +
                ", leituras=" + leituras +
                ", problemas=" + problemas +
                '}';
    }
}
