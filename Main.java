public class Main {

    // Método que recibe dos parámetros
    public static double calcularPromedio(double nota1, double nota2) {
        double promedio = (nota1 + nota2) / 2;
        return promedio;
    }

    public static void main(String[] args) {

        double nota1 = 8.5;
        double nota2 = 9.0;

        double resultado = calcularPromedio(nota1, nota2);

        System.out.println("El promedio es: " + resultado);
    }
}
