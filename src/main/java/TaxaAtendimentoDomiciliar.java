public class TaxaAtendimentoDomiciliar extends ServicoDecorator{
    public TaxaAtendimentoDomiciliar(ServicoVeterinario servicoDecorado) {
        super(servicoDecorado);
    }

    @Override
    public float getValor() {
        return this.servicoDecorado.getValor() + 50.00f;
    }

    @Override
    public String getDescricao() {
        return this.servicoDecorado.getDescricao() + " + Taxa Domiciliar";
    }
}
