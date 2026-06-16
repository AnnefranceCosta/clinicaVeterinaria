import java.util.ArrayList;
import java.util.List;

public class Atendimento {
    private Tutor tutor;
    private Animal animal;
    private SituacaoAtendimento situacao;
    private List<Ouvinte> ouvintes = new ArrayList<>();

    private ServicoVeterinario servico;

    public Atendimento(Tutor tutor, Animal animal, ServicoVeterinario servico) {
        this.tutor = tutor;
        this.animal = animal;
        this.servico = servico;
        this.situacao = new Agendado();
    }

    public Atendimento(Tutor tutor, Animal animal) {
        this(tutor, animal, new Consulta());
    }

    public float getValorFinal() {
        return this.servico.getValor();
    }

    public String getDescricaoServico() {
        return this.servico.getDescricao();
    }

    public void adicionarOuvinte(Ouvinte ouvinte) {
        this.ouvintes.add(ouvinte);
    }

    public void notificarOuvintes() {
        for (Ouvinte o : ouvintes) o.atualizar(this);
    }

    public void setSituacao(SituacaoAtendimento situacao) {
        this.situacao = situacao; this.notificarOuvintes();
    }

    public SituacaoAtendimento getSituacao() {
        return this.situacao;
    }

    public void atender() {
        this.situacao.atender(this);
    }

    public void finalizar() {
        this.situacao.finalizar(this);
    }

    public void cancelar() {
        this.situacao.cancelar(this);
    }
}
