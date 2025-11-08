public class Rectangulo implements Figura {
    private final double base;
    private final double altura;

    //  LA SIGUIENTE ES RECTANGULO SE RESPESTA EL COMPORTAMIENTO LSP

    // IGUAL UNA PEQUEÑA NOTIFICACION SI HAY ERROR COMO LO NEGATIVO

    public Rectangulo(double base, double altura) {
        if (base < 0 || altura < 0) throw new IllegalArgumentException("LA BASE Y LA ALTURA NO PUEDEN SER NEGATIVAS");
        this.base = base;
        this.altura = altura;
    }

    // RESPETAMOS EL USO DE LA INTERFAZ FIGURA

    @Override
    public double calcularArea() {
        return base * altura;
    }
}
