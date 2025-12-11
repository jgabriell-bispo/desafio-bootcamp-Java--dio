package desafio.bootcamp.dominio;

public abstract class Conteudo {

    protected String titulo;
    protected String descricao;

    protected static final int XP_PADRAO = 10;

    public Conteudo(String titulo) {
        this.titulo = titulo;
    }

    public abstract int cacularXp();

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
