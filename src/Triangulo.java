public class Triangulo implements Figura {
    private final double base;
    private final double altura;

    // EN TRINGUALO ES EL MISMO CODIGO TAMBIEON EL CALCULO ES POR BASE Y POR ALTURA

    public Triangulo(double base, double altura) {
        if (base < 0 || altura < 0) throw new IllegalArgumentException("INGRESE NUMEROS POSITOVOS NO PUEDE SER NEGATIVOS");
        this.base = base;
        this.altura = altura;
    }

    //RESPETAMOS LA INTERFAZ

    @Override
    public double calcularArea() {
        return (base * altura) / 2.0;
    }
}
