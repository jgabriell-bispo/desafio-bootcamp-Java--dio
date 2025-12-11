package desafio.bootcamp.dominio;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

public class Bootcamp extends Conteudo{
    private final LocalDate dataInicial = LocalDate.now();
    private final LocalDate dataFinal = dataInicial.plusDays(45);
    private Set<Dev> devsInscritos = new HashSet<>();
    private Set<Conteudo> conteudos = new LinkedHashSet<>();

    public Bootcamp() {
    }

    public Bootcamp(String nome) {
        this.setTitulo(nome);
    }

    public String getNome() { return getTitulo(); }

    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescricao() {
        return descricao;
    }

    public LocalDate getDataInicial() {
        return dataInicial;
    }

    public LocalDate getDataFinal() {
        return dataFinal;
    }

    public Set<Dev> getDevsInscritos() {
        return devsInscritos;
    }

    public Set<Conteudo> getConteudos() {
        return conteudos;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Bootcamp boootcamp = (Bootcamp) o;
        return Objects.equals(getNome(), boootcamp.getNome()) && Objects.equals(descricao, boootcamp.descricao) && Objects.equals(devsInscritos, boootcamp.devsInscritos) && Objects.equals(conteudos, boootcamp.conteudos);
    }
    @Override
    public String toString() {
        return "Bootcamp {" +
                "nome='" + getNome() + '\'' +
                ", periodo=" + dataInicial + " a " + dataFinal +
                ", conteudos=" + conteudos.size() + " itens" +
                ", devsInscritos=" + devsInscritos.size() +
                '}';
    }
    @Override
    public int hashCode() {
        return Objects.hash(getNome(), descricao, conteudos);
    }
}
