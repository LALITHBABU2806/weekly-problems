import java.util.Scanner;

public class problem33 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double salary, bonus;

        System.out.print("Enter the salary: ");
        salary = input.nextDouble();

        System.out.print("Enter the bonus: ");
        bonus = input.nextDouble();

        double totalIncome = salary + bonus;

        System.out.println("The salary is INR " + salary +
                           " and bonus is INR " + bonus +
                           ". Hence Total Income is INR " + totalIncome);

        input.close();
    }
}