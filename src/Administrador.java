public class Administrador extends Usuario {
    
    public Administrador(String nome, String email, String senha, String endereco, String telefone) {
        super(nome, email, senha, endereco, telefone);
    }

    @Override
    public void exibirMenu() {
        System.out.println("--- Painel do Administrador ---");
        System.out.println("1. Cadastrar Produto | 2. Relatório de Vendas");
    }
}