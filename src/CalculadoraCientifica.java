// Clase CalculadoraCientifica con el metodo sobreescrito
// y metodos propios como potencia, raizCuadrada, logaritmo, seno y coseno
public class CalculadoraCientifica implements Calculable{
    @Override
    public double calcular(double a, double b, String opcion) {
        return switch (opcion){
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> a / b;
            default -> 0;
        };
    }
    public double potencia(double base, double exponente) {
        return Math.pow(base, exponente);
    }

    public double raizCuadrada(double numero) {
        return Math.sqrt(numero);
    }

    public double logaritmo(double numero) {
        return Math.log(numero);
    }

    public double seno(double angulo) {
        return Math.sin(Math.toRadians(angulo));
    }

    public double coseno(double angulo) {
        return Math.cos(Math.toRadians(angulo));
    }
}
