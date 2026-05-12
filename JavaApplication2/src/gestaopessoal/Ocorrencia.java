package gestaopessoal;

import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author aluno
 */
public class Ocorrencia {

    private int identificadorOcorrencia;
    private String tipo;
    private Date data;
    private String hora;
    private String status;

    private ArrayList<Equipe> equipes;

    public Ocorrencia() {
        equipes = new ArrayList<>();
    }

    public int getIdentificadorOcorrencia() {
        return this.identificadorOcorrencia;
    }

    public void setIdentificadorOcorrencia(int identificadorOcorrencia) {
        this.identificadorOcorrencia = identificadorOcorrencia;
    }

    public String getTipo() {
        return this.tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Date getData() {
        return this.data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public String getHora() {
        return this.hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
