import java.util.*;

public class TemperatureConverter {

	// Celsius to Fahrenheit
	static double celsiusToFahrenheit(double c) {
		return (c * 9 / 5) + 32;
	}

	// Fahrenheit to Celsius
	static double fahrenheitToCelsius(double f) {
		return (f - 32) * 5 / 9;
	}

	// Celsius to Kelvin
	static double celsiusToKelvin(double c) {
		return c + 273.15;
	}

	// Kelvin to Celsius
	static double kelvinToCelsius(double k) {
		return k - 273.15;
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("===== TEMPERATURE CONVERTER =====");
		System.out.println("1. Celsius to Fahrenheit");
		System.out.println("2. Fahrenheit to Celsius");
		System.out.println("3. Celsius to Kelvin");
		System.out.println("4. Kelvin to Celsius");

		System.out.print("Enter your choice: ");
		int choice = sc.nextInt();

		System.out.print("Enter temperature: ");
		double temp = sc.nextDouble();

		switch (choice) {

		case 1:
			System.out.println("Result: "
			                   + celsiusToFahrenheit(temp) + " °F");
			break;

		case 2:
			System.out.println("Result: "
			                   + fahrenheitToCelsius(temp) + " °C");
			break;

		case 3:
			System.out.println("Result: "
			                   + celsiusToKelvin(temp) + " K");
			break;

		case 4:
			if (temp < 0) {
				System.out.println("Invalid Kelvin temperature");
			} else {
				System.out.println("Result: "
				                   + kelvinToCelsius(temp) + " °C");
			}
			break;

		default:
			System.out.println("Invalid choice!");
		}

		sc.close();
	}
}
