public class ServicoDeCheckout {

    private final ServicoDeCalculo servicoDeCalculo;
    private final ServicoDePagamento servicoDePagamento;
    private final ServicoDeNotificacao servicoDeNotificacao;

    public ServicoDeCheckout(
            ServicoDeCalculo servicoDeCalculo,
            ServicoDePagamento servicoDePagamento,
            ServicoDeNotificacao servicoDeNotificacao
    ) {
        this.servicoDeCalculo = servicoDeCalculo;
        this.servicoDePagamento = servicoDePagamento;
        this.servicoDeNotificacao = servicoDeNotificacao;
    }

    public void finalizarCompra() {
        double total = servicoDeCalculo.calcularTotal();
        servicoDePagamento.processarPagamento(total);
        servicoDeNotificacao.enviarConfirmacao("Sua compra no valor de R$ " + total + " foi realizada com sucesso!");
    }
}