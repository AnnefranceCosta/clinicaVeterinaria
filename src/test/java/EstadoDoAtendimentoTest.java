import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

public class EstadoDoAtendimentoTest {
    private Atendimento atendimento;
    private Tutor tutor;
    private Animal animal;

    @Before
    public void setUp() {
        tutor = new Tutor("Carlos");
        animal = new Animal("Mel", "Cachorro");
        atendimento = new Atendimento(tutor, animal);
    }

    @Test
    public void deveIniciarComoAgendado() {
        assertEquals("Agendado", atendimento.getSituacao().getNomeSituacao());
    }

    @Test
    public void deveTransicionarAgendadoParaEmAtendimento() {
        atendimento.atender();
        assertEquals("Em Atendimento", atendimento.getSituacao().getNomeSituacao());
    }

    @Test
    public void deveTransicionarAgendadoParaCancelado() {
        atendimento.cancelar();
        assertEquals("Cancelado", atendimento.getSituacao().getNomeSituacao());
    }

    @Test
    public void deveTransicionarEmAtendimentoParaFinalizado() {
        atendimento.atender();
        atendimento.finalizar();
        assertEquals("Finalizado", atendimento.getSituacao().getNomeSituacao());
    }

    @Test
    public void deveLancarExcecaoAoCancelarAtendimentoEmAndamento() {
        try {
            atendimento.atender();
            atendimento.cancelar();
            fail("Deveria ter lançado IllegalStateException");
        } catch (IllegalStateException e) {
            assertEquals("Não é possível cancelar um atendimento que já iniciou. Ele deve ser finalizado.", e.getMessage());
        }
    }

    @Test
    public void deveLancarExcecaoAoMudarSituacaoDeAtendimentoFinalizado() {
        try {
            atendimento.atender();
            atendimento.finalizar();
            atendimento.cancelar();
            fail("Deveria ter lançado IllegalStateException");
        } catch (IllegalStateException e) {
            assertEquals("Um atendimento finalizado não pode ser cancelado.", e.getMessage());
        }
    }
}
