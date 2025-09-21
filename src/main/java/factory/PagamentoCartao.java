package factory;

public class PagamentoCartao implements IPagamento {

    @Override
    public String pagar(Float valor) {
        return "Pagamento no Cartao: " + valor;
    }


}
