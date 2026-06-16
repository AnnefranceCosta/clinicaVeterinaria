import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class CalculoAtendimentoTest {
    private Tutor tutor;
    private Animal animal;

    @Before
    public void setUp() {
        tutor = new Tutor("Mariana");
        animal = new Animal("Pipoca", "Gato");
    }

    @Test
    public void deveCalcularValorConsultaApenasBase() {
        ServicoVeterinario servico = new Consulta();
        Atendimento atendimento = new Atendimento(tutor, animal, servico);

        assertEquals(150.00f, atendimento.getValorFinal(), 0.01f);
    }

    @Test
    public void deveCalcularPrecoComMultiplasRegrasCombinadas() {
        ServicoVeterinario servico = new Consulta();

        servico = new BanhoPosConsulta(servico);

        servico = new TaxaAtendimentoDomiciliar(servico);

        servico = new DescontoAnimalAdotado(servico);

        Atendimento atendimento = new Atendimento(tutor, animal, servico);

        assertEquals(216.00f, atendimento.getValorFinal(), 0.01f);
        assertTrue(atendimento.getDescricaoServico().contains("Banho Pós-Consulta"));
        assertTrue(atendimento.getDescricaoServico().contains("Desconto Animal Adotado"));
    }
}
