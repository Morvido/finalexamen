import java.util.Arrays;
import java.util.List;

// LAS LIBERIRAS QUE IMPORTE PARA ESTE PROGRAMA

public class Main {
    public static void main(String[] args) {
        Figura c = new Circulo(5);
        Figura r = new Rectangulo(4, 3);
        Figura t = new Triangulo(6, 2);
        Figura p = new Pentagono(3, 2.06); // lado=3, apotema=2.06 aprox

        List<Figura> figuras = Arrays.asList(c, r, t, p);

        CalculadoraDeAreas calc = new CalculadoraDeAreas();
        double total = calc.calcularAreaTotal(figuras);

        //ACA SE EJECUTA LA CALCULADORRA Y SE UTILIZA EL IMPLEMENTE DE STREAMS PARA CORROBORAR
        // EL RESULTADO ESTA PARTE ES OPCIONAL PERO LA USE PARA GARANTIZAR EL RESULTADO

        System.out.println("Área total = " + total);
        System.out.println("Área total (streams) = " + calc.calcularAreaTotalStream(figuras));
    }
}
