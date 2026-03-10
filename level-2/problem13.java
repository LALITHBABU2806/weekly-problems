import java.util.Scanner;

public class problem13 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double perimeter;

        System.out.print("Enter the perimeter of the square: ");
        perimeter = input.nextDouble();

        // Perimeter of square = 4 × side
        double side = perimeter / 4;

        System.out.println("The length of the side is " + side +
                           " whose perimeter is " + perimeter);

        input.close();
    }
}
