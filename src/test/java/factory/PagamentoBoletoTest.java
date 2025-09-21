package factory;


import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class PagamentoBoletoTest {

    @Test
    public void devePagarBoleto() {
        IPagamento pagamento = PagamentoFactory.criarPagamento("Boleto");
        assertEquals("Pagamento no Boleto: 1000.0", pagamento.pagar(1000.0f));
    }
}