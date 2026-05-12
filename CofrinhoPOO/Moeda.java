// Classe abstrata que representa uma moeda genérica
public abstract class Moeda {

    // Valor da moeda
    protected double valor;

    // Construtor da moeda
    public Moeda(double valor) {
        this.valor = valor;
    }

    // Método para exibir informações da moeda
    public abstract void info();

    // Método para converter o valor da moeda para Real
    public abstract double converter();
}