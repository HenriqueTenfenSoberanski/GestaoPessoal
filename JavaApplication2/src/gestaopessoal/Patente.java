package gestaopessoal;


public class Patente {

    private int identificadorPatente;
    private String nome;
    private String descricao;
    private int nivelHierarquico;

    public Patente() {
    }

    public int getIdentificadorPatente() {
        return this.identificadorPatente;
    }

    public void setIdentificadorPatente(int identificadorPatente) {
        this.identificadorPatente = identificadorPatente;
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

    public int getNivelHierarquico() {
        return this.nivelHierarquico;
    }

    public void setNivelHierarquico(int nivelHierarquico) {
        this.nivelHierarquico = nivelHierarquico;
    }
}
