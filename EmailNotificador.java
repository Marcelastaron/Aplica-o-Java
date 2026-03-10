
package exercicio5.notificacao;

public class EmailNotificador implements Notificador {

    private String enderecoEmail;

    public EmailNotificador(String enderecoEmail) {
        this.enderecoEmail = enderecoEmail;
    }

    @Override
    public void enviar(String mensagem) {
        System.out.println("  [E-mail] Para: " + enderecoEmail);
        System.out.println("  [E-mail] Mensagem: " + mensagem);
    }
}
