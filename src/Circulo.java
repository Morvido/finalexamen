public class Circulo implements Figura {
    private final double radio;

    // UNA PEQUEÑA IMPLEMENTACION PARA VER SI EL CICULO  NO FUNCIONA
    // SE UTILIZA LA FUNCION DE DOUBLE POR SI SE MANEJA DECIMALES
    // Y SE UTILIZA LA FUNCION DE RADIO UNA IMPLEMENTACION DE JAVA

    public Circulo(double radio) {
        if (radio < 0) throw new IllegalArgumentException("ERROR EL RADIO NO PUEDE SER NEGATIVO.");
        this.radio = radio;
    }
// ACA HAGO EL LLAMADO DE LA INTERFAZ FIGURA
    // calculararea ()
    // ESTA LA OPERACION DE MATH PI * RADIO

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }
}
