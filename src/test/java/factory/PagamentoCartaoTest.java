package factory;


import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class PagamentoCartaoTest {

    @Test
    public void devePagarCartao() {
        IPagamento pagamento = new PagamentoCartao();
        assertEquals("Pagamento no Cartao: 1000.0", pagamento.pagar(1000.0f));
    }
}