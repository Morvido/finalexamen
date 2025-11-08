import java.util.List;

public class CalculadoraDeAreas {

    // Versión clásica
    public double calcularAreaTotal(List<Figura> figuras) {
        double total = 0.0;
        for (Figura f : figuras) {
            total += f.calcularArea(); // Polimorfismo, sin if/instanceof
        }
        return total;
    }

    // (Opcional) Versión con streams
    public double calcularAreaTotalStream(List<Figura> figuras) {
        return figuras.stream()
                .mapToDouble(Figura::calcularArea)
                .sum();
    }
}
