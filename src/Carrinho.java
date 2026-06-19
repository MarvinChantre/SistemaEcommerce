import java.util.ArrayList;
import java.util.List;

public class Carrinho {
    // Agregação: O Carrinho agrupa vários Produtos
    private List<Produto> itens = new ArrayList<>();

    public void adicionarProduto(Produto p) {
        if(p.verificarEstoque()) {
            itens.add(p);
            System.out.println(p.getNome() + " adicionado ao carrinho!");
        } else {
            System.out.println("Produto sem estoque.");
        }
    }

    public void removerProduto(Produto p) {
        if(itens.remove(p)) {
            System.out.println(p.getNome() + " removido do carrinho.");
        }
    }

    public double calcularTotal() {
        double total = 0;
        for(Produto p : itens) total += p.getPreco();
        return total;
    }

    public List<Produto> getItens() { return itens; }
    public void limpar() { itens.clear(); }
}