public abstract class Usuario {
    // Encapsulamento: Atributos protegidos para acesso pelas subclasses
    protected String nome;
    protected String email;
    protected String senha;
    protected String endereco;
    protected String telefone;

    // Construtor completo
    public Usuario(String nome, String email, String senha, String endereco, String telefone) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.endereco = endereco;
        this.telefone = telefone;
    }

    // Abstração e Polimorfismo: Obriga as subclasses a terem o seu próprio menu
    public abstract void exibirMenu(); 

    public String getNome() { return nome; }
    public String getEmail() { return email; }

    // Validação básica
    public boolean autenticar(String emailInput, String senhaInput) {
        return this.email.equals(emailInput) && this.senha.equals(senhaInput);
    }
}