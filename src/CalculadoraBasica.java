// Clase CalculadoraBasica con el metodo sobreescrito
public class CalculadoraBasica implements Calculable {
    @Override
    public double calcular(double a, double b, String opcion) {
        return switch (opcion) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> a / b;
            default -> 0;
        };
    }
}
