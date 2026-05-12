// Classe que representa a moeda Real
public class Real extends Moeda {

    public Real(double valor) {
        super(valor);
    }

    // Exibe informações da moeda
    @Override
    public void info() {
        System.out.println("Moeda: Real | Valor: R$ " + valor);
    }

    // Como já está em Real, não precisa converter
    @Override
    public double converter() {
        return valor;
    }
}