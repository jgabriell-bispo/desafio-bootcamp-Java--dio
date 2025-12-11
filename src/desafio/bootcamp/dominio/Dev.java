package desafio.bootcamp.dominio;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

public class Dev {
    private String nome;
    private int idade;
    private Set<Conteudo> conteudosInscritos = new LinkedHashSet<>();
    private Set<Conteudo> conteudosConcluidos = new LinkedHashSet<>();


    public Dev() {
    }

    public Dev(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public void inscreverBootcamp(Boootcamp boootcamp) {
        this.conteudosInscritos.addAll(boootcamp.getConteudos());
        boootcamp.getDevsInscritos().add(this);
    }

    public void progredir() {
        Optional<Conteudo> first = this.conteudosInscritos.stream().findFirst();
        if (first.isPresent()) {
            this.conteudosConcluidos.add(first.get());
            this.conteudosInscritos.remove(first.get());
        } else {
            System.err.println("Você não está inscrito no bootcamp");
        }

    }

    public double cacularTotalXp() {
        return this.conteudosConcluidos.stream().mapToDouble(Conteudo::cacularXp).sum();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public Set<Conteudo> getConteudosInscritos() {
        return conteudosInscritos;
    }

    public void setConteudosInscritos(Set<Conteudo> conteudosInscritos) {
        this.conteudosInscritos = conteudosInscritos;
    }

    public Set<Conteudo> getConteudosConcluidos() {
        return conteudosConcluidos;
    }

    public void setConteudosConcluidos(Set<Conteudo> conteudosConcluidos) {
        this.conteudosConcluidos = conteudosConcluidos;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Dev dev = (Dev) o;
        return !(!Objects.equals(nome, dev.nome) || !Objects.equals(conteudosInscritos, dev.conteudosInscritos) || !Objects.equals(conteudosConcluidos, dev.conteudosConcluidos));
    }

    @Override
    public String toString() {
        return "Dev{" +
                "nome='" + nome + '\'' +
                ", idade=" + idade +
                ", conteudosInscritos=" + conteudosInscritos +
                ", conteudosConcluidos=" + conteudosConcluidos +
                '}';
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, conteudosInscritos, conteudosConcluidos);


    }
}
