public class promedio {
     // Método que recibe tres notas y retorna el promedio
    public static double calcularPromedio(double nota1, double nota2, double nota3) {
        double promedio = (nota1 + nota2 + nota3) / 3;
        return promedio;
    }

    public static void main(String[] args) {
        // Ejemplo de uso
        double n1 = 8.5;
        double n2 = 7.0;
        double n3 = 9.2;

        double resultado = calcularPromedio(n1, n2, n3);
        System.out.println("El promedio es: " + resultado);
    }
}
