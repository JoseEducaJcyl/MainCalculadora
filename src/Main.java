// Clase Main con el metodo main para ejecutar el codigo
public class Main {
    public static void main(String[] args) {
        // Se cran dos objetos, calculadoraB y calculadoraC
        Calculable calculableB = new CalculadoraBasica();
        Calculable calculableC = new CalculadoraCientifica();

        //Se prueba el metodo
        System.out.println(calculableB.calcular(5,5,"+"));
        System.out.println(calculableC.calcular(5,5,"-"));

        //Se prueba el metodos de la clase CalculadoraCientifica
        CalculadoraCientifica cientifica = new CalculadoraCientifica();
        System.out.println(cientifica.potencia(5,5));
        System.out.println(cientifica.calcular(5,5,"+"));
    }
}