public class ProcessadorPagamentoCartao implements ServicoDePagamento {
    @Override
    public void processarPagamento(double valor) {
        System.out.println("Processando o pagamento de R$ " + valor + " com cartão de crédito...");
    }
}