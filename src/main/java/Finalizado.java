public class Finalizado implements SituacaoAtendimento{

    @Override
    public void agendar(Atendimento atendimento) {
        throw new IllegalStateException("Atendimento finalizado.");
    }

    @Override
    public void atender(Atendimento atendimento) {
        throw new IllegalStateException("Atendimento finalizado.");
    }

    @Override
    public void finalizar(Atendimento atendimento) {
        throw new IllegalStateException("Atendimento já finalizado.");
    }

    @Override
    public void cancelar(Atendimento atendimento) {
        throw new IllegalStateException("Um atendimento finalizado não pode ser cancelado.");
    }

    @Override
    public String getNomeSituacao() {
        return "Finalizado";
    }
}
