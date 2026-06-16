public class BanhoPosConsulta extends ServicoDecorator{
    public BanhoPosConsulta(ServicoVeterinario servicoDecorado) {
        super(servicoDecorado);
    }

    @Override
    public float getValor() {
        // Pega o valor do serviço interno e soma o preço do banho
        return this.servicoDecorado.getValor() + 40.00f;
    }

    @Override
    public String getDescricao() {
        return this.servicoDecorado.getDescricao() + " + Banho Pós-Consulta";
    }
}
