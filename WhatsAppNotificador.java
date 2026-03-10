
package exercicio5.notificacao;

public class WhatsAppNotificador implements Notificador {

    private String numeroTelefone;

    public WhatsAppNotificador(String numeroTelefone) {
        this.numeroTelefone = numeroTelefone;
    }

    @Override
    public void enviar(String mensagem) {
        System.out.println("  [WhatsApp] Para: " + numeroTelefone);
        System.out.println("  [WhatsApp] Mensagem: " + mensagem);
    }
}
