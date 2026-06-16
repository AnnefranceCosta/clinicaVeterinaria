public class Cancelado implements SituacaoAtendimento{

    @Override
    public void agendar(Atendimento atendimento) {
        throw new IllegalStateException("Atendimento cancelado.");
    }

    @Override
    public void atender(Atendimento atendimento) {
        throw new IllegalStateException("Atendimento cancelado.");
    }

    @Override
    public void finalizar(Atendimento atendimento) {
        throw new IllegalStateException("Atendimento cancelado.");
    }

    @Override
    public void cancelar(Atendimento atendimento) {
        throw new IllegalStateException("Atendimento já cancelado.");
    }

    @Override
    public String getNomeSituacao() {
        return "Cancelado";
    }
}
