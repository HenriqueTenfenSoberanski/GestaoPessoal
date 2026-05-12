/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestaopessoal;

/**
 *
 * @author aluno
 */
import java.util.ArrayList;
import java.util.List;

public class Usuario {

    private int identificador;
    private String login;
    private String senha;
    private String perfil;

    private List<Bombeiro> bombeirosGerenciados;
    
    public Usuario() {
        this.bombeirosGerenciados = new ArrayList<>();  
    }

    public int getIdentificador() {
        return this.identificador;
    }

    public void setIdentificador(int identificador) {
        this.identificador = identificador;
    }

    public String getLogin() {
        return this.login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return this.senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getPerfil() {
        return this.perfil;
    }

    public void setPerfil(String perfil) {
        this.perfil = perfil;
    }

    public List<Bombeiro> getBombeirosGerenciados() {
        return this.bombeirosGerenciados;
    }

    public void setBombeirosGerenciados(List<Bombeiro> bombeirosGerenciados) {
        this.bombeirosGerenciados = bombeirosGerenciados;
    }
}