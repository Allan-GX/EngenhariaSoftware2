public class PagamentoBoleto implements Pagamento {
    @Override
    public void processarPagamento(double valor) {
        double acrescimo = valor * 0.05;
        double valorFinal = valor + acrescimo;
        System.out.println("O Pagamento foi processado com sucesso!");
        System.out.println("O valor foi:" + valorFinal);
    }
}
