
package exercicio5.notificacao;
import java.util.Scanner;
public class MainEx5 {

public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("-----------------------------------------");
        System.out.println("        SISTEMA DE PEDIDOS            ");
        System.out.println("-----------------------------------------");

      
        System.out.print("\nNumero do pedido: ");
        int numero;
        try {
            numero = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Numero invalido!");
            sc.close();
            return;
        }

        System.out.print("Nome do produto: ");
        String produto = sc.nextLine().trim();

        System.out.print("Valor total (ex: 299.90): R$ ");
        double valor;
        try {
            valor = Double.parseDouble(sc.nextLine().trim().replace(",", "."));
        } catch (NumberFormatException e) {
            System.out.println("Valor invalido!");
            sc.close();
            return;
        }

   
        System.out.println("\nComo deseja receber a notificacao?");
        System.out.println("  [1] WhatsApp");
        System.out.println("  [2] E-mail");
        System.out.print("Opcao: ");

        int opcao;
        try {
            opcao = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Opcao invalida!");
            sc.close();
            return;
        }

     
        Notificador notificador;

        switch (opcao) {
            case 1:
                System.out.print("Digite seu numero de WhatsApp: ");
                String telefone = sc.nextLine().trim();
                notificador = new WhatsAppNotificador(telefone);
                break;

            case 2:
                System.out.print("Digite seu e-mail: ");
                String email = sc.nextLine().trim();
                notificador = new EmailNotificador(email);
                break;

            default:
                System.out.println("Opcao invalida!");
                sc.close();
                return;
        }

        // cria o pedido injetando o notificador escolhido 
        // Pedido nao sabe qual notificador recebeu — so sabe que e um Notificador
        Pedido pedido = new Pedido(numero, produto, valor, notificador);
        pedido.finalizarCompra();

        sc.close();
    }
}
