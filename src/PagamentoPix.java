public class PagamentoPix implements Pagamento {

    @Override
    public void processarPagamento(double valor) {
        System.out.println("O Pagamento foi processado com sucesso!");
        System.out.println("O valor foi:" + valor);
    }
}
