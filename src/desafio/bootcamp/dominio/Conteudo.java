package desafio.bootcamp.dominio;

public class Conteudo implements CalcularXp{

    protected String titulo;
    protected String descricao;

    protected static final int XP_PADRAO = 10;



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

    @Override
    public int cacularXp() {
        return 0;
    }
}
