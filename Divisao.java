public class Divisao {
    public double dividir(double a, double b) {
        if (b == 0) throw new ArithmeticException("divisao por zero");
        return a / b;
    }
}
