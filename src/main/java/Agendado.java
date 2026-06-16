public class Agendado implements SituacaoAtendimento{
    @Override
    public void agendar(Atendimento atendimento) {
        throw new IllegalStateException("O atendimento já está agendado.");
    }

    @Override
    public void atender(Atendimento atendimento) {
        atendimento.setSituacao(new EmAtendimento());
    }

    @Override
    public void finalizar(Atendimento atendimento) {
        throw new IllegalStateException("Não é possível finalizar um atendimento que ainda não começou.");
    }

    @Override
    public void cancelar(Atendimento atendimento) {
        atendimento.setSituacao(new Cancelado());
    }

    @Override
    public String getNomeSituacao() {
        return "Agendado";
    }
}
