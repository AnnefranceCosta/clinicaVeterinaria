public class RecepcaoOuvinte implements Ouvinte{
    @Override
    public void atualizar(Atendimento atendimento) {
        if (atendimento.getSituacao().getNomeSituacao().equals("Finalizado")) {
            System.out.println("Aviso para a Recepção: O atendimento foi concluído. Liberar cobrança.");
        }
    }
}
