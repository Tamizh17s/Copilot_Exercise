import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> history = new ArrayList<>();

        while (true) {
            printMenu();
            System.out.print("Choose an option: ");
            String choice = sc.nextLine().trim();
            try {
                int opt = Integer.parseInt(choice);
                if (opt == 8) {
                    System.out.println("Exiting. Goodbye!");
                    break;
                }
                switch (opt) {
                    case 1:
                        double c1 = promptForValue(sc, "Enter Celsius: ");
                        double f1 = TemperatureConverter.celsiusToFahrenheit(c1);
                        String r1 = String.format("C -> F: %.2f °C = %.2f °F", c1, f1);
                        System.out.println(r1);
                        history.add(r1);
                        break;
                    case 2:
                        double f2 = promptForValue(sc, "Enter Fahrenheit: ");
                        double c2 = TemperatureConverter.fahrenheitToCelsius(f2);
                        String r2 = String.format("F -> C: %.2f °F = %.2f °C", f2, c2);
                        System.out.println(r2);
                        history.add(r2);
                        break;
                    case 3:
                        double c3 = promptForValue(sc, "Enter Celsius: ");
                        double k3 = TemperatureConverter.celsiusToKelvin(c3);
                        String r3 = String.format("C -> K: %.2f °C = %.2f K", c3, k3);
                        System.out.println(r3);
                        history.add(r3);
                        break;
                    case 4:
                        double k4 = promptForValue(sc, "Enter Kelvin: ");
                        double c4 = TemperatureConverter.kelvinToCelsius(k4);
                        String r4 = String.format("K -> C: %.2f K = %.2f °C", k4, c4);
                        System.out.println(r4);
                        history.add(r4);
                        break;
                    case 5:
                        double f5 = promptForValue(sc, "Enter Fahrenheit: ");
                        double k5 = TemperatureConverter.fahrenheitToKelvin(f5);
                        String r5 = String.format("F -> K: %.2f °F = %.2f K", f5, k5);
                        System.out.println(r5);
                        history.add(r5);
                        break;
                    case 6:
                        double k6 = promptForValue(sc, "Enter Kelvin: ");
                        double f6 = TemperatureConverter.kelvinToFahrenheit(k6);
                        String r6 = String.format("K -> F: %.2f K = %.2f °F", k6, f6);
                        System.out.println(r6);
                        history.add(r6);
                        break;
                    case 7:
                        printHistory(history);
                        break;
                    default:
                        System.out.println("Invalid option.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid numeric menu option.");
            }
        }

        sc.close();
    }

    private static void printMenu() {
        System.out.println("--- Temperature Converter ---");
        System.out.println("1) Celsius -> Fahrenheit");
        System.out.println("2) Fahrenheit -> Celsius");
        System.out.println("3) Celsius -> Kelvin");
        System.out.println("4) Kelvin -> Celsius");
        System.out.println("5) Fahrenheit -> Kelvin");
        System.out.println("6) Kelvin -> Fahrenheit");
        System.out.println("7) Show conversion history");
        System.out.println("8) Exit");
    }

    private static double promptForValue(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number, try again.");
            }
        }
    }

    private static void printHistory(List<String> history) {
        if (history.isEmpty()) {
            System.out.println("No conversions this session.");
            return;
        }
        System.out.println("--- Conversion History ---");
        for (int i = 0; i < history.size(); i++) {
            System.out.printf("%d) %s%n", i + 1, history.get(i));
        }
    }
}
