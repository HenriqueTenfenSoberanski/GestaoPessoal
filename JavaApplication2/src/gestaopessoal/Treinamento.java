package gestaopessoal;

import java.util.Date;

public class Treinamento {

    private int identificadorTreinamento;
    private String nome;
    private String descricao;
    private double cargaHoraria;
    private Date dataRealizacao;

    public Treinamento() {
    }

    public int getIdentificadorTreinamento() {
        return this.identificadorTreinamento;
    }

    public void setIdentificadorTreinamento(int identificadorTreinamento) {
        this.identificadorTreinamento = identificadorTreinamento;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return this.descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getCargaHoraria() {
        return this.cargaHoraria;
    }

    public void setCargaHoraria(double cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    public Date getDataRealizacao() {
        return this.dataRealizacao;
    }

    public void setDataRealizacao(Date dataRealizacao) {
        this.dataRealizacao = dataRealizacao;
    }
}
