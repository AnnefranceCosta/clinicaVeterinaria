public interface SituacaoAtendimento {
    public void agendar(Atendimento atendimento);
    public void atender(Atendimento atendimento);
    public void finalizar(Atendimento atendimento);
    public void cancelar(Atendimento atendimento);
    String getNomeSituacao();
}
