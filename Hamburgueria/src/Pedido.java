import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private int idPedido;
    private Cliente cliente;
    private List<ItemCardapio> itens = new ArrayList<>();

    public Pedido(int idPedido, Cliente cliente) {
        this.idPedido = idPedido;
        this.cliente = cliente;

    }

    public void adicionarItem(ItemCardapio item) {

        itens.add(item);

    }

    public double calcularTotalPedido() {

        int totalPedido = 0;

        for (ItemCardapio itemCardapio : itens) {

            totalPedido += itemCardapio.calcularPrecoVenda();

        }

        return totalPedido;

    }

    public void imprimirRecibo() {

        System.out.println("Pedido ID: " + idPedido);
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("-------------------------------------------");
        System.out.println("Itens Comprados:");

        for (ItemCardapio item : itens) {
            System.out.println("- " + item.getNome());
            System.out.printf("  Preço de Custo: R$ %.2f\n", item.calcularCustoTotal());
            System.out.printf("  Preço de Venda: R$ %.2f\n", item.calcularPrecoVenda());
            System.out.println("-------------------------------------------");
        }

        System.out.printf("TOTAL A PAGAR: R$ %.2f\n", calcularTotalPedido());
        System.out.println("-------------------------------------------\n");
    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<ItemCardapio> getItens() {
        return itens;
    }

    public void setItens(List<ItemCardapio> itens) {
        this.itens = itens;
    }

    @Override
    public String toString() {
        return "Pedido [idPedido=" + idPedido + ", cliente=" + cliente + ", itens=" + itens + "]";
    }

}
