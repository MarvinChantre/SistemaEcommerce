import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Inicialização de Dados
        Cliente cliente = new Cliente("Marvin", "aluno@um.edu.cv", "1234", "Mindelo", "9999999");
        Produto p1 = new Produto(1, "Teclado Mecânico", "Switches Red", 4500.0, "Periféricos", 5);
        Produto p2 = new Produto(2, "Mouse Gamer", "10000 DPI", 2500.0, "Periféricos", 10);

        System.out.println("Bem-vindo ao E-commerce POO");
        cliente.exibirMenu();
        
        // Fluxo: Adicionar ao Carrinho
        cliente.getCarrinho().adicionarProduto(p1);
        cliente.getCarrinho().adicionarProduto(p2);
        
        System.out.println("Total atual: CVE " + cliente.getCarrinho().calcularTotal());
        
        // Fluxo: Finalizar Pedido
        System.out.println("A processar pedido...");
        Pedido novoPedido = new Pedido(cliente);
        
        novoPedido.exibirResumo();
        System.out.println("Pedido finalizado com sucesso! O carrinho foi limpo e o estoque atualizado.");
        
        scanner.close();
    }
}