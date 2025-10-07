public class MainApplication {

    public static void main(String[] args) {
        ServicoDeCalculo calculadora = new CalculadoraTotalCarrinho();
        ServicoDePagamento pagamento = new ProcessadorPagamentoCartao();
        ServicoDeNotificacao notificador = new ServicoEmailConfirmacao();

        ServicoDeCheckout checkout = new ServicoDeCheckout(calculadora, pagamento, notificador);

        checkout.finalizarCompra();
    }
}