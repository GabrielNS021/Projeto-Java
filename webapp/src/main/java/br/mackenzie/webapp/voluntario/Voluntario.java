package br.mackenzie.webapp.voluntario;

import java.util.List;
import br.mackenzie.webapp.projeto.Projeto;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "voluntarios")
public class Voluntario {

    @Id
    @GeneratedValue
    private long id;

    private String nome;
    private String email;
    private String senha;
    private String nascimento;
    private String cpf;

    @ManyToMany
    @JoinTable(
        name = "inscricoes",
        joinColumns = @JoinColumn(name = "voluntario_id"),
        inverseJoinColumns = @JoinColumn(name = "projeto_id")
    )
    private List<Projeto> projetosInscritos;

    public Voluntario() {}

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getNascimento() {
        return nascimento;
    }

    public void setNascimento(String nascimento) {
        this.nascimento = nascimento;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public List<Projeto> getProjetosInscritos() {
        return projetosInscritos;
    }

    public void setProjetosInscritos(List<Projeto> projetosInscritos) {
        this.projetosInscritos = projetosInscritos;
    }
}
