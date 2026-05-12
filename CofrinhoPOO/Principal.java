import java.util.Scanner;

// Classe principal responsável pelo menu do sistema
public class Principal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Cofrinho cofrinho = new Cofrinho();

        int opcao;

        // Loop principal do programa
        do {
            System.out.println("\n=== COFRINHO ===");
            System.out.println("1 - Adicionar moeda");
            System.out.println("2 - Remover moeda");
            System.out.println("3 - Listar moedas");
            System.out.println("4 - Calcular total em Real");
            System.out.println("0 - Sair");

            opcao = sc.nextInt();

            switch (opcao) {

                case 1:
                    System.out.println("Escolha a moeda:");
                    System.out.println("1 - Real");
                    System.out.println("2 - Dólar");
                    System.out.println("3 - Euro");

                    int tipo = sc.nextInt();

                    System.out.print("Digite o valor: ");
                    double valor = sc.nextDouble();

                    // Criação da moeda usando herança
                    if (tipo == 1) {
                        cofrinho.adicionar(new Real(valor));
                    } else if (tipo == 2) {
                        cofrinho.adicionar(new Dolar(valor));
                    } else if (tipo == 3) {
                        cofrinho.adicionar(new Euro(valor));
                    } else {
                        System.out.println("Tipo de moeda inválido!");
                    }
                    break;

                case 2:
                    cofrinho.listar();
                    System.out.print("Digite o índice da moeda que deseja remover: ");
                    int indice = sc.nextInt();
                    cofrinho.remover(indice);
                    break;

                case 3:
                    cofrinho.listar();
                    break;

                case 4:
                    double total = cofrinho.calcularTotalEmReal();
                    System.out.println("Total convertido em Real: R$ " + total);
                    break;

                case 0:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}