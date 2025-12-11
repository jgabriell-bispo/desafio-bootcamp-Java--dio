package desafio.bootcamp.dominio;

import java.util.HashSet;
import java.util.Set;

public class Curso extends Conteudo {

    private int cargaHoraria;
    private Set<Dev> devsInscritos = new HashSet<>();

    public Curso(String titulo, int cargaHoraria) {
        this.titulo = titulo;
        this.cargaHoraria = cargaHoraria;
    }

    public Set<Dev> getDevsInscritos() {
        return devsInscritos;
    }

    public void setDevsInscritos(Set<Dev> devsInscritos) {
        this.devsInscritos = devsInscritos;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    @Override
    public String toString() {
        return "Curso {" +
                "titulo='" + getTitulo() + '\'' +
                ", descricao='" + getDescricao() + '\'' +
                ", cargaHoraria=" + cargaHoraria + "h" +
                '}';
    }

    @Override
    public int cacularXp() {
        return XP_PADRAO * cargaHoraria;
    }
}
