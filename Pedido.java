
package exercicio5.notificacao;
public class Pedido {

    private int    numero;
    private String produto;
    private double valorTotal;

  
    private Notificador notificador;

    public Pedido(int numero, String produto, double valorTotal, Notificador notificador) {
        this.numero      = numero;
        this.produto     = produto;
        this.valorTotal  = valorTotal;
        this.notificador = notificador;
    }

    
    public void finalizarCompra() {
        System.out.println("\n+======================================+");
        System.out.println("|         RESUMO DO PEDIDO             |");
        System.out.println("+======================================+");
        System.out.println("  Numero  : #" + numero);
        System.out.println("  Produto : " + produto);
        System.out.printf ("  Total   : R$ %.2f%n", valorTotal);
        System.out.println("+======================================+");
        System.out.println("  Pedido finalizado! Enviando notificacao...");
        System.out.println("--------------------------------------");
        // chama o contrato — polimorfismo decide qual implementacao executar
        notificador.enviar("Seu pedido chegou!");
        System.out.println("--------------------------------------");
    }
}
