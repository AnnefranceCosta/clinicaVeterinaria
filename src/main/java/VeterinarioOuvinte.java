public class VeterinarioOuvinte implements OuvinteAtendimento {
    @Override
    public void atualizar(Atendimento atendimento) {
        if (atendimento.getSituacao().getNomeSituacao().equals("Cancelado")) {
            System.out.println("Aviso para o Veterinário: Um atendimento foi cancelado.");
        }
    }
}
