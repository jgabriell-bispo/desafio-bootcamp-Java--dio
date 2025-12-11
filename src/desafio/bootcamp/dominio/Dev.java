package desafio.bootcamp.dominio;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

public class Dev  {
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

    public void incricaoConteudos(Conteudo conteudo) {
        if(conteudo instanceof Bootcamp){
            Bootcamp bootcamp = (Bootcamp) conteudo;
            this.conteudosInscritos.addAll(bootcamp.getConteudos());
            bootcamp.getDevsInscritos().add(this);
        } else if(conteudo instanceof Curso){
            this.conteudosInscritos.add(conteudo);
        }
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
        List<String> nomesInscritos = this.conteudosInscritos.stream()
                .map(Conteudo::getTitulo)
                .toList();

        List<String> nomesConcluidos = this.conteudosConcluidos.stream()
                .map(Conteudo::getTitulo)
                .toList();

        return "Dev {" +
                "nome='" + nome + '\'' +
                ", xpTotal=" + cacularTotalXp() +
                ", inscritos=" + nomesInscritos +
                ", concluidos=" + nomesConcluidos +
                '}';
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, conteudosInscritos, conteudosConcluidos);


    }
}
