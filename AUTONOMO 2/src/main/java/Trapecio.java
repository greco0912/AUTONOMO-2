public class Trapecio {

    private int baseMayor;
    private int baseMenor;
    private int altura;
    private int ladoIzquierdo;
    private int ladoDerecho;

    public Trapecio(int baseMayor, int baseMenor, int altura,
                    int ladoIzquierdo, int ladoDerecho) {
        this.baseMayor = baseMayor;
        this.baseMenor = baseMenor;
        this.altura = altura;
        this.ladoIzquierdo = ladoIzquierdo;
        this.ladoDerecho = ladoDerecho;
    }

    public double calcularArea() {
        return ((baseMayor + baseMenor) * altura) / 2.0;
    }

    public double calcularPerimetro() {
        return baseMayor + baseMenor +
                ladoIzquierdo + ladoDerecho;
    }
}
