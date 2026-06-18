public class TutorOuvinte implements OuvinteAtendimento {
    private String nome;

    public TutorOuvinte(String nome) {
        this.nome = nome;
    }

    @Override
    public void atualizar(Atendimento atendimento) {
        if (atendimento.getSituacao().getNomeSituacao().equals("Em Atendimento")) {
            System.out.println("Aviso para o Tutor " + this.nome + ": O atendimento do seu pet começou!");
        }
    }
}
