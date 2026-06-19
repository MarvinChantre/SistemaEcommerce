# Trabalho Prático Final - Programação Orientada por Objetos
**Universidade do Mindelo**
**Aluno:** Marvin Chantre

## 1. Manual do Usuário
O Sistema de Comércio Eletrônico permite que Clientes cadastrem-se, adicionem produtos ao carrinho e finalizem pedidos. Administradores podem gerenciar o estoque de produtos e gerar relatórios do sistema.
Para iniciar a aplicação, compile os arquivos Java e execute a classe `Main`. A interface via terminal apresentará os menus de navegação.

## 2. Justificativa de Tecnologias
O sistema foi desenvolvido utilizando Java puro (Standard Edition). Optou-se por não utilizar frameworks externos complexos para manter o foco na aplicação direta dos pilares da POO (Encapsulamento, Herança, Polimorfismo e Composição), conforme os critérios de avaliação. A persistência de dados foi projetada para um banco de dados relacional acessado via JDBC.

## 3. Diagrama de Casos de Uso
```mermaid
usecaseDiagram
    actor Cliente
    actor Administrador
    usecase "Fazer Login" as UC1
    usecase "Gerenciar Produtos (CRUD)" as UC2
    usecase "Gerenciar Usuários" as UC3
    usecase "Adicionar ao Carrinho" as UC4
    usecase "Finalizar Pedido" as UC5
    usecase "Gerar Relatórios" as UC6
    
    Cliente --> UC1
    Cliente --> UC4
    Cliente --> UC5
    Administrador --> UC1
    Administrador --> UC2
    Administrador --> UC3
    Administrador --> UC6
```
## 4. Diagrama de Classes   
```mermaid
classDiagram
    class Usuario {
        <<abstract>>
        -String nome
        -String email
        -String senha
        -String endereco
        -String telefone
        +autenticar(email, senha) boolean
    }
    class Cliente {
        -Carrinho carrinho
        +exibirMenu()
    }
    class Administrador {
        +exibirMenu()
        +gerarRelatorioVendas()
    }
    Usuario <|-- Cliente : Herança
    Usuario <|-- Administrador : Herança

    class Produto {
        -String nome
        -String descricao
        -double preco
        -String categoria
        -int estoque
        +getNome() String
        +getPreco() double
        +verificarEstoque() boolean
        +reduzirEstoque()
    }

    class Carrinho {
        -List~Produto~ itens
        +adicionarProduto(Produto p)
        +calcularTotal() double
        +getItens() List
        +limpar()
    }

    class Pedido {
        -List~Produto~ itens
        -double total
        -String status
        -Date dataCompra
    }

    Cliente "1" *-- "1" Carrinho : Composição
    Carrinho "1" o-- "*" Produto : Agregação
    Cliente "1" --> "*" Pedido : Associação
```
