import java.util.ArrayList;
import java.util.List;

public class ItemCardapio {

    private int id;
    private String nome;
    private List<Insumo> ingredientes = new ArrayList<>();

    public ItemCardapio(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public void adicionarIngrediente(Insumo insumo) {

        ingredientes.add(insumo);

    }

    public double calcularCustoTotal() {

        double precoTotal = 0;

        for (Insumo insumo : ingredientes) {

            precoTotal += insumo.getPreco();

        }

        return precoTotal;
    }

    public double calcularPrecoVenda() {

        return calcularCustoTotal() * 1.40;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Insumo> getIngredientes() {
        return ingredientes;
    }

    public void setIngredientes(List<Insumo> ingredientes) {
        this.ingredientes = ingredientes;
    }

    @Override
    public String toString() {
        return "ItemCardapio [id=" + id + ", nome=" + nome + ", ingredientes=" + ingredientes + "]";
    }

}
