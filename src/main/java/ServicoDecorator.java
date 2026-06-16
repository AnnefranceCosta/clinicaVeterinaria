public abstract class ServicoDecorator extends ServicoVeterinario{
    protected ServicoVeterinario servicoDecorado;

    public ServicoDecorator(ServicoVeterinario servicoDecorado) {
        super(servicoDecorado.getDescricao(), servicoDecorado.getValor());
        this.servicoDecorado = servicoDecorado;
    }

    @Override
    public abstract float getValor();

    @Override
    public abstract String getDescricao();
}
