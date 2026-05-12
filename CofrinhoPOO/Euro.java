// Classe que representa a moeda Euro
public class Euro extends Moeda {

    public Euro(double valor) {
        super(valor);
    }

    // Exibe informações da moeda
    @Override
    public void info() {
        System.out.println("Moeda: Euro | Valor: € " + valor);
    }

    // Converte Euro para Real
    @Override
    public double converter() {
        return valor * 5.5;
    }
}