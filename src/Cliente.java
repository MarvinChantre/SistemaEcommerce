public class Cliente extends Usuario {
    // Composição: O Cliente TEM UM Carrinho
    private Carrinho carrinho;

    public Cliente(String nome, String email, String senha, String endereco, String telefone) {
        // Herança: Chama o construtor da superclasse Usuario
        super(nome, email, senha, endereco, telefone);
        this.carrinho = new Carrinho();
    }

    public Carrinho getCarrinho() { return carrinho; }

    @Override
    public void exibirMenu() {
        System.out.println("--- Painel do Cliente: " + this.nome + " ---");
        System.out.println("1. Ver Produtos | 2. Ver Carrinho | 3. Finalizar Pedido");
    }
}