package gestaopessoal;

import java.util.Date;
import java.util.ArrayList;

public class Bombeiro {

    private int identificadorBombeiro;
    private String nome;
    private String cpf;
    private String matricula;
    private Date dataNascimento;
    private String especialidade;
    private String contato;
    private String status;

    private Patente patente;

    private ArrayList<Equipe> equipes;
    private ArrayList<Ocorrencia> ocorrencias;
    private ArrayList<EscalaServico> escalasServico;
    private ArrayList<Treinamento> treinamentos;

    public Bombeiro() { 
        equipes = new ArrayList<>();
        ocorrencias = new ArrayList<>();
        escalasServico = new ArrayList<>();
        treinamentos = new ArrayList<>();
    }

    public int getIdentificadorBombeiro() {
        return this.identificadorBombeiro;
    }

    public void setIdentificadorBombeiro(int identificadorBombeiro) {
        this.identificadorBombeiro = identificadorBombeiro;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return this.cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getMatricula() {
        return this.matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public Date getDataNascimento() {
        return this.dataNascimento;
    }

    public void setDataNascimento(Date dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getEspecialidade() {
        return this.especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public String getContato() {
        return this.contato;
    }

    public void setContato(String contato) {
        this.contato = contato;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Patente getPatente() {
        return this.patente;
    }

    public void setPatente(Patente patente) {
        this.patente = patente;
    }

    public ArrayList<Equipe> getEquipes() {
        return this.equipes;
    }

    public void setEquipes(ArrayList<Equipe> equipes) {
        this.equipes = equipes;
    }

    public ArrayList<Ocorrencia> getOcorrencias() {
        return this.ocorrencias;
    }

    public void setOcorrencias(ArrayList<Ocorrencia> ocorrencias) {
        this.ocorrencias = ocorrencias;
    }

    public ArrayList<EscalaServico> getEscalasServico() {
        return this.escalasServico;
    }

    public void setEscalasServico(ArrayList<EscalaServico> escalasServico) {
        this.escalasServico = escalasServico;
    }

    public ArrayList<Treinamento> getTreinamentos() {
        return this.treinamentos;
    }

    public void setTreinamentos(ArrayList<Treinamento> treinamentos) {
        this.treinamentos = treinamentos;
    }
}