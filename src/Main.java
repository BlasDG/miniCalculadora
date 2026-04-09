//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        miniCalculadoraEjemplo calc = new miniCalculadoraEjemplo();
        double numNegativo = -25.5;
        double numPositivo = 49.0;
        double abs = calc.valorAbsoluto(numNegativo);
        System.out.println("El valor absoluto de " + numNegativo + " es: " + abs);
        double raiz = calc.raizCuadrada(numPositivo);
        System.out.println("La raíz cuadrada de " + numPositivo + " es: " + raiz);
    }
}

