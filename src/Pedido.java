import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Pedido {
    private List<Produto> itens;
    private double precoTotal;
    private Date dataCompra;
    private String status;

    public Pedido(Cliente cliente) {
        // Copia os itens do carrinho do cliente para o pedido fechado
        this.itens = new ArrayList<>(cliente.getCarrinho().getItens());
        this.precoTotal = cliente.getCarrinho().calcularTotal();
        this.dataCompra = new Date();
        this.status = "PROCESSANDO";
        
        // Atualiza o estoque de cada produto comprado
        for(Produto p : this.itens) {
            p.reduzirEstoque();
        }
        
        // Esvazia o carrinho do cliente
        cliente.getCarrinho().limpar();
    }

    public void exibirResumo() {
        System.out.println("\n--- Resumo do Pedido ---");
        System.out.println("Data: " + dataCompra);
        System.out.println("Status: " + status);
        System.out.println("Total: CVE " + precoTotal);
        System.out.println("Quantidade de itens: " + itens.size());
    }
}