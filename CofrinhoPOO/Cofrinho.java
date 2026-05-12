import java.util.ArrayList;

// Classe que representa o Cofrinho
public class Cofrinho {

    // Lista que armazena todas as moedas
    private ArrayList<Moeda> listaMoedas = new ArrayList<>();

    // Método para adicionar uma moeda ao cofrinho
    public void adicionar(Moeda moeda) {
        listaMoedas.add(moeda);
        System.out.println("Moeda adicionada com sucesso!");
    }

    // Método para remover uma moeda pelo índice
    public void remover(int indice) {
        if (indice >= 0 && indice < listaMoedas.size()) {
            listaMoedas.remove(indice);
            System.out.println("Moeda removida com sucesso!");
        } else {
            System.out.println("Índice inválido!");
        }
    }

    // Método para listar todas as moedas do cofrinho
    public void listar() {
        if (listaMoedas.isEmpty()) {
            System.out.println("O cofrinho está vazio.");
        } else {
            System.out.println("Moedas no cofrinho:");
            for (int i = 0; i < listaMoedas.size(); i++) {
                System.out.print(i + " - ");
                listaMoedas.get(i).info();
            }
        }
    }

    // Método que calcula o total convertido para Real
    public double calcularTotalEmReal() {
        double total = 0;

        // Uso de polimorfismo: cada moeda calcula sua conversão
        for (Moeda moeda : listaMoedas) {
            total += moeda.converter();
        }

        return total;
    }
}