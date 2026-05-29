package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa um pedido realizado por um cliente.
 *
 * Demonstra:
 *   - contador static de instâncias (requisito Q2-12)
 *   - composição com ItemPedido
 *   - cálculo automático do total
 */
public class Pedido {

    // Contador static de instâncias criadas (requisito Q2-12)
    private static int totalPedidosCriados = 0;

    private int           id;
    private Cliente       cliente;
    private List<ItemPedido> itens;
    private String        status;
    private String        formaPagamento;
    private String        data;
    private String        horario;
    private double        valorTotal;

    public Pedido(int id, Cliente cliente, String formaPagamento, String data, String horario) {
        this.id             = id;
        this.cliente        = cliente;
        this.formaPagamento = formaPagamento;
        this.data           = data;
        this.horario        = horario;
        this.itens          = new ArrayList<>();
        this.status         = "PENDENTE";
        this.valorTotal     = 0.0;

        totalPedidosCriados++;
    }

    /** Retorna quantos pedidos foram criados desde o início do programa. */
    public static int getTotalPedidosCriados() {
        return totalPedidosCriados;
    }

    /** Adiciona um item ao pedido e recalcula o total automaticamente. */
    public void adicionarItem(ItemPedido item) {
        itens.add(item);
        recalcularTotal();
    }

    /** Recalcula o valor total somando todos os itens. */
    private void recalcularTotal() {
        double soma = 0;
        for (ItemPedido item : itens) {
            soma += item.getSubtotal();
        }
        this.valorTotal = soma;
    }

    // ── Getters e Setters ──────────────────────────────────────────

    public int getId()                          { return id; }
    public void setId(int id)                   { this.id = id; }

    public Cliente getCliente()                 { return cliente; }
    public void setCliente(Cliente cliente)     { this.cliente = cliente; }

    public List<ItemPedido> getItens()          { return itens; }
    public void setItens(List<ItemPedido> itens){ this.itens = itens; }

    public String getStatus()                   { return status; }
    public void setStatus(String status)        { this.status = status; }

    public String getFormaPagamento()                       { return formaPagamento; }
    public void setFormaPagamento(String formaPagamento)    { this.formaPagamento = formaPagamento; }

    public String getData()                     { return data; }
    public void setData(String data)            { this.data = data; }

    public String getHorario()                  { return horario; }
    public void setHorario(String horario)      { this.horario = horario; }

    public double getValorTotal()               { return valorTotal; }

    @Override
    public String toString() {
        return String.format("Pedido{id=%d, cliente='%s', itens=%d, total=R$%.2f, status='%s'}",
                id, cliente.getNome(), itens.size(), valorTotal, status);
    }
}
