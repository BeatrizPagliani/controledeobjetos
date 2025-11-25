import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GerenciadorEstoque estoque = new GerenciadorEstoque();
        boolean executando = true;

        System.out.println("=== SISTEMA DE CONTROLE DE ESTOQUE ===");

        while (executando) {
            System.out.println("\nEscolha uma opção:");
            System.out.println("1. Adicionar Produto");
            System.out.println("2. Listar Produtos");
            System.out.println("3. Atualizar Quantidade");
            System.out.println("4. Remover Produto");
            System.out.println("5. Sair");
            System.out.print("Opção: ");

            int opcao = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcao) {
                case 1:
                    System.out.print("Nome do produto: ");
                    String nome = scanner.nextLine();
                    System.out.print("Quantidade inicial: ");
                    int qtd = scanner.nextInt();
                    System.out.print("Preço: ");
                    double preco = scanner.nextDouble();
                    estoque.adicionarProduto(nome, qtd, preco);
                    break;

                case 2:
                    estoque.listarProdutos();
                    break;

                case 3:
                    System.out.print("ID do produto: ");
                    int idAtualizar = scanner.nextInt();
                    System.out.print("Nova quantidade: ");
                    int novaQtd = scanner.nextInt();
                    estoque.atualizarQuantidade(idAtualizar, novaQtd);
                    break;

                case 4:
                    System.out.print("ID do produto a remover: ");
                    int idRemover = scanner.nextInt();
                    estoque.removerProduto(idRemover);
                    break;

                case 5:
                    executando = false;
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }
        scanner.close();
    }
}