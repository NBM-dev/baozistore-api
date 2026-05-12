// Classe que representa a moeda Dólar
public class Dolar extends Moeda {

    public Dolar(double valor) {
        super(valor);
    }

    // Exibe informações da moeda
    @Override
    public void info() {
        System.out.println("Moeda: Dólar | Valor: US$ " + valor);
    }

    // Converte Dólar para Real 
    @Override
    public double converter() {
        return valor * 5.0;
    }
}