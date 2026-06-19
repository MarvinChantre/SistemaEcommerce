public class Produto {
    // Encapsulamento: Atributos privados
    private int id;
    private String nome;
    private String descricao;
    private double preco;
    private String categoria;
    private int estoque;

    public Produto(int id, String nome, String descricao, double preco, String categoria, int estoque) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.categoria = categoria;
        this.estoque = estoque;
    }

    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    
    public boolean verificarEstoque() { 
        return estoque > 0; 
    }
    
    public void reduzirEstoque() {
        if (estoque > 0) estoque--;
    }
}