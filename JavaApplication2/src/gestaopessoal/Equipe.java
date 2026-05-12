package gestaopessoal;

/**
 *
 * @author aluno
 */
public class Equipe {

    private int identificadorEquipe;
    private String nome;
    private String tipo;
    private String status;

    public Equipe() {
    }

    
    public int getIdentificadorEquipe() {
        return this.identificadorEquipe;
    }

    public void setIdentificadorEquipe(int identificadorEquipe) {
        this.identificadorEquipe = identificadorEquipe;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return this.tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
