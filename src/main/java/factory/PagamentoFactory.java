package factory;

public class PagamentoFactory {

    public static IPagamento criarPagamento(String tipo){
        Class classe = null;
        Object objeto = null;

        try{
            classe = Class.forName("factory.Pagamento" + tipo);
            objeto = classe.newInstance();
        } catch (Exception e){
            throw new IllegalArgumentException("Pagamento inexistente");
        }

        if (!(objeto instanceof IPagamento)){
            throw new IllegalArgumentException("Pagamento inválido");
        }

        return (IPagamento) objeto;

    }

}
