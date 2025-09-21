package factory;

public class PagamentoBoleto implements IPagamento{
    @Override
    public String pagar(Float valor) {
        return "Pagamento no Boleto: " + valor;
    }
}
