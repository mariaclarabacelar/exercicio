public class ServicoEmailConfirmacao implements ServicoDeNotificacao {
    @Override
    public void enviarConfirmacao(String mensagem) {
        System.out.println("Enviando e-mail de confirmação: '" + mensagem + "'");
    }
}