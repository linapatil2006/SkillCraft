import java.util.Scanner;

public class TemperatureConverter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Temperature Converter");
        System.out.println("1. Celsius");
        System.out.println("2. Fahrenheit");
        System.out.println("3. Kelvin");

        System.out.print("Enter the unit of input temperature (1-3): ");
        int choice = sc.nextInt();

        System.out.print("Enter the temperature value: ");
        double temp = sc.nextDouble();

        double celsius = 0, fahrenheit = 0, kelvin = 0;

        switch (choice) {
            case 1: // Celsius input
                celsius = temp;
                fahrenheit = (temp * 9/5) + 32;
                kelvin = temp + 273.15;
                break;

            case 2: // Fahrenheit input
                celsius = (temp - 32) * 5/9;
                fahrenheit = temp;
                kelvin = celsius + 273.15;
                break;

            case 3: // Kelvin input
                celsius = temp - 273.15;
                fahrenheit = (celsius * 9/5) + 32;
                kelvin = temp;
                break;

            default:
                System.out.println("Invalid Choice!");
                return;
        }

        System.out.println("\nConverted Temperatures:");
        System.out.println("Celsius: " + celsius);
        System.out.println("Fahrenheit: " + fahrenheit);
        System.out.println("Kelvin: " + kelvin);

        sc.close();
    }
}