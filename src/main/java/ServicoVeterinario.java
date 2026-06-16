public abstract class ServicoVeterinario {
    private String descricao;
    private float valorBase;

    public ServicoVeterinario(String descricao, float valorBase) {
        this.descricao = descricao;
        this.valorBase = valorBase;
    }

    public String getDescricao() {
        return descricao;
    }

    public float getValor() {
        return valorBase;
    }
}
