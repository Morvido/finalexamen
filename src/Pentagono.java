public class Pentagono implements Figura {
    private final double lado;
    private final double apotema;

    //AGREGUE ESTA NUEVA FIGURA PARA DEMOSTRAR QUE EL CODIGO ES APTO
    // Y PUEDE IMPLEMENTAR NUEVAS FIGURAS PARA MANTENERSE MANTENIENDO EL CODIGO PRINCIPAL

    public Pentagono(double lado, double apotema) {
        if (lado < 0 || apotema < 0) throw new IllegalArgumentException("lOS LADOS NO PUEDEN SER NEGATIVOS ");
        this.lado = lado;
        this.apotema = apotema;
    }

    @Override
    public double calcularArea() {

        //ESTA ES LA FORMUJLA PARA CALCULAR UN PENTAGONO
        // QUISE COMPLICAR LA FIGURA PORQUE CUADRADO ES MUY REDUNDANTE Y SERIA LO MISMO
        // ES PARA COMPROBAR EL RESULTADO EN CONSOLA

        double perimetro = 5 * lado;
        return (perimetro * apotema) / 2.0;
    }
}

