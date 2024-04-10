public class Quarto {
    private long id;
    private String descricao;
    private Long tipo;

    public Quarto() {
        this.id = 0;
        this.descricao = "";
        this.tipo = Long.parseLong("0");
    }

    public Quarto(long id, String descricao, Long tipo) {
        this.id = id;
        this.descricao = descricao;
        this.tipo = tipo;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Long getTipo() {
        return tipo;
    }

    public void setTipo(Long tipo) {
        this.tipo = tipo;
    }
}
