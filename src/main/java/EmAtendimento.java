public class EmAtendimento implements SituacaoAtendimento{
    @Override
    public void agendar(Atendimento atendimento) {
        throw new IllegalStateException("Não é possível agendar um atendimento que já está em curso.");
    }

    @Override
    public void atender(Atendimento atendimento) {
        throw new IllegalStateException("O atendimento já está em curso.");
    }

    @Override
    public void finalizar(Atendimento atendimento) {
        atendimento.setSituacao(new Finalizado());
    }

    @Override
    public void cancelar(Atendimento atendimento) {
        throw new IllegalStateException("Não é possível cancelar um atendimento que já iniciou. Ele deve ser finalizado.");
    }

    @Override
    public String getNomeSituacao() {
        return "Em Atendimento";
    }
}
