import java.util.ArrayList;
import java.util.List;

public class GerenciadorEstoque {
    private List<Produto> produtos;
    private int proximoId;

    public GerenciadorEstoque() {
        this.produtos = new ArrayList<>();
        this.proximoId = 1; 
    }

  
    public void adicionarProduto(String nome, int quantidade, double preco) {
        Produto novoProduto = new Produto(proximoId++, nome, quantidade, preco);
        produtos.add(novoProduto);
        System.out.println("Produto adicionado com sucesso!");
    }


    public void listarProdutos() {
        if (produtos.isEmpty()) {
            System.out.println("O estoque está vazio.");
            return;
        }
        System.out.println("\n--- LISTA DE PRODUTOS ---");
        for (Produto p : produtos) {
            System.out.println(p);
        }
        System.out.println("-------------------------");
    }

    private Produto buscarPorId(int id) {
        for (Produto p : produtos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public void atualizarQuantidade(int id, int novaQuantidade) {
        Produto p = buscarPorId(id);
        if (p != null) {
            p.setQuantidade(novaQuantidade);
            System.out.println("Quantidade atualizada com sucesso!");
        } else {
            System.out.println("Produto não encontrado.");
        }
    }

    public void removerProduto(int id) {
        Produto p = buscarPorId(id);
        if (p != null) {
            produtos.remove(p);
            System.out.println("Produto removido com sucesso!");
        } else {
            System.out.println("Produto não encontrado.");
        }
    }
}