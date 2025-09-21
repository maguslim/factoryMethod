package factory;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

public class PagamentoFactoryTest  {



    @Test
    public void deveRetornarPagamentoInexistente() {
        try {
            IPagamento pagamento = PagamentoFactory.criarPagamento("pix");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Pagamento inexistente", e.getMessage());
        }
    }



    @Test
    public void deveRetornarPagamentoInvalido() {
        try{
            IPagamento pagamento = PagamentoFactory.criarPagamento("Carne");
            fail();

        } catch (IllegalArgumentException e) {
            assertEquals("Pagamento inválido", e.getMessage());
        }


    }
}