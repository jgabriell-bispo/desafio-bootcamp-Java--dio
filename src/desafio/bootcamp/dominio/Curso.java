package desafio.bootcamp.dominio;

public class Curso extends Conteudo {

    private int cargaHoraria;

    public Curso(String titulo, int cargaHoraria) {
        super(titulo);
        this.cargaHoraria = cargaHoraria;
    }


    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    @Override
    public String toString() {
        return "Curso{" +
                "titulo='" + titulo + '\'' +
                ", cargaHoraria=" + cargaHoraria +
                '}';
    }

    @Override
    public int cacularXp() {
        return XP_PADRAO * cargaHoraria;
    }
}
