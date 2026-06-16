public class DescontoAnimalAdotado extends ServicoDecorator{
    public DescontoAnimalAdotado(ServicoVeterinario servicoDecorado) {
        super(servicoDecorado);
    }

    @Override
    public float getValor() {
        // Pega o valor do serviço interno e desconta 10%
        return this.servicoDecorado.getValor() * 0.90f;
    }

    @Override
    public String getDescricao() {
        return this.servicoDecorado.getDescricao() + " + Desconto Animal Adotado";
    }
}
