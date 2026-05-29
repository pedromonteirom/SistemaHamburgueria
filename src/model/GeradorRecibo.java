package model;

/**
 * Responsável por gerar e exibir o recibo de um pedido.
 
 *   Gerar e formatar o recibo é outra responsabilidade. Princípio da Responsabilidade Única (SRP).
 */
public class GeradorRecibo {

    private static final String LINHA = "================================================";

    private final Pedido pedido;

    public GeradorRecibo(Pedido pedido) {
        this.pedido = pedido;
    }

    /** Exibe o recibo formatado no console. */
    public void exibir() {
        System.out.println(gerar());
    }

    /**
     * Monta o recibo como texto e retorna a String completa.
     * Separar gerar() de exibir() permite salvar o recibo em arquivo futuramente.
     */
    public String gerar() {
        StringBuilder sb = new StringBuilder();

        sb.append("\n").append(LINHA).append("\n");
        sb.append("         HAMBURGUERIA DIAMANTINA\n");
        sb.append("              RECIBO DO PEDIDO\n");
        sb.append(LINHA).append("\n");
        sb.append(String.format("Pedido #%-5d   Data: %s  Hora: %s%n",
                pedido.getId(), pedido.getData(), pedido.getHorario()));
        sb.append(String.format("Cliente: %s%n", pedido.getCliente().getNome()));
        sb.append(String.format("Status:  %s%n", pedido.getStatus()));
        sb.append(LINHA).append("\n");
        sb.append("ITENS:\n");

        for (ItemPedido item : pedido.getItens()) {
            sb.append(item).append("\n");
        }

        sb.append(LINHA).append("\n");
        sb.append(String.format("  TOTAL:              R$ %.2f%n", pedido.getValorTotal()));
        sb.append(String.format("  Pagamento: %s%n", pedido.getFormaPagamento()));
        sb.append(LINHA).append("\n");
        sb.append("  Obrigado pela preferencia! Volte sempre.\n");
        sb.append(LINHA).append("\n");

        return sb.toString();
    }
}
