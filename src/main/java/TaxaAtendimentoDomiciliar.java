public class TaxaAtendimentoDomiciliar extends ServicoDecorator{
    public TaxaAtendimentoDomiciliar(ServicoVeterinario servicoDecorado) {
        super(servicoDecorado);
    }

    @Override
    public float getValor() {
        // Pega o valor do serviço interno e soma 50 reais
        return this.servicoDecorado.getValor() + 50.00f;
    }

    @Override
    public String getDescricao() {
        return this.servicoDecorado.getDescricao() + " + Taxa Domiciliar";
    }
}
