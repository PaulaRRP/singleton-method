import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        TemperatureConverter converter = TemperatureConverter.getInstance();

        System.out.println("=== Conversor de Temperatura (Singleton Pattern) ===");
        System.out.println("Escolha o tipo de conversão:");
        System.out.println("1 - Celsius para Fahrenheit");
        System.out.println("2 - Fahrenheit para Celsius");
        System.out.print("Digite sua escolha: ");

        int choice = scanner.nextInt();

        System.out.print("Digite a temperatura a ser convertida: ");
        double value = scanner.nextDouble();

        double result;

        if (choice == 1) {
            result = converter.celsiusToFahrenheit(value);
            System.out.printf("%.2f°C = %.2f°F\n", value, result);
        } else if (choice == 2) {
            result = converter.fahrenheitToCelsius(value);
            System.out.printf("%.2f°F = %.2f°C\n", value, result);
        } else {
            System.out.println("Opção inválida!");
        }

        scanner.close();
    }
}