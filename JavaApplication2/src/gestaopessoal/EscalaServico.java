package gestaopessoal;

/**
 *
 * @author aluno
 */

import java.util.Date;

public class EscalaServico {

    private int identificadorEscala;
    private Date data;
    private String turno;

    private Bombeiro bombeiro;

    public EscalaServico() {
    }

    public int getIdentificadorEscala() {
        return this.identificadorEscala;
    }

    public void setIdentificadorEscala(int identificadorEscala) {
        this.identificadorEscala = identificadorEscala;
    }

    public Date getData() {
        return this.data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public String getTurno() {
        return this.turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    public Bombeiro getBombeiro() {
        return this.bombeiro;
    }

    public void setBombeiro(Bombeiro bombeiro) {
        this.bombeiro = bombeiro;
    }
}
