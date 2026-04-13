import java.util.Scanner;

public class problem32 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double fahrenheit;

        System.out.print("Enter temperature in Fahrenheit: ");
        fahrenheit = input.nextDouble();

        // Formula: (°F − 32) × 5/9 = °C
        double celsiusResult = (fahrenheit - 32) * 5 / 9;

        System.out.println("The " + fahrenheit + " fahrenheit is " 
                           + celsiusResult + " celsius");

        input.close();
    }
}