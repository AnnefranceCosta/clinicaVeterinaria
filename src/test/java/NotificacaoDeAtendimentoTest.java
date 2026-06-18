import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class NotificacaoDeAtendimentoTest {
    private Atendimento atendimento;

    private static class OuvinteEspiao implements OuvinteAtendimento {
        boolean foiNotificado = false;
        String situacaoRecebida = "";

        @Override
        public void atualizar(Atendimento atendimento) {
            this.foiNotificado = true;
            this.situacaoRecebida = atendimento.getSituacao().getNomeSituacao();
        }
    }

    @Before
    public void setUp() {
        Tutor tutor = new Tutor("Carlos");
        Animal animal = new Animal("Mel", "Cachorro");
        atendimento = new Atendimento(tutor, animal);
    }

    @Test
    public void deveNotificarOuvinteQuandoSituacaoMudar() {
        OuvinteEspiao espiao = new OuvinteEspiao();
        atendimento.adicionarOuvinte(espiao);

        atendimento.atender();

        assertTrue(espiao.foiNotificado);
        assertEquals("Em Atendimento", espiao.situacaoRecebida);
    }

    @Test
    public void deveNotificarMultiplosOuvintesAoMesmoTempo() {
        OuvinteEspiao espiao1 = new OuvinteEspiao();
        OuvinteEspiao espiao2 = new OuvinteEspiao();

        atendimento.adicionarOuvinte(espiao1);
        atendimento.adicionarOuvinte(espiao2);

        atendimento.cancelar();

        assertTrue(espiao1.foiNotificado);
        assertTrue(espiao2.foiNotificado);
        assertEquals("Cancelado", espiao1.situacaoRecebida);
        assertEquals("Cancelado", espiao2.situacaoRecebida);
    }
}
