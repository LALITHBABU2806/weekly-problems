import java.util.Scanner;

public class problem34 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // String inputs
        String name, fromCity, viaCity, toCity;

        // Distance inputs (in miles)
        double fromToVia, viaToFinalCity;

        // Time inputs (in minutes)
        double timeFromToVia, timeViaToFinalCity;

        System.out.print("Enter your name: ");
        name = input.nextLine();

        System.out.print("Enter from city: ");
        fromCity = input.nextLine();

        System.out.print("Enter via city: ");
        viaCity = input.nextLine();

        System.out.print("Enter destination city: ");
        toCity = input.nextLine();

        System.out.print("Enter distance from " + fromCity + " to " + viaCity + " (in miles): ");
        fromToVia = input.nextDouble();

        System.out.print("Enter distance from " + viaCity + " to " + toCity + " (in miles): ");
        viaToFinalCity = input.nextDouble();

        System.out.print("Enter time from " + fromCity + " to " + viaCity + " (in minutes): ");
        timeFromToVia = input.nextDouble();

        System.out.print("Enter time from " + viaCity + " to " + toCity + " (in minutes): ");
        timeViaToFinalCity = input.nextDouble();

        // Total calculations
        double totalDistanceMiles = fromToVia + viaToFinalCity;

        // Convert miles to kilometers (1 mile = 1.6 km)
        double totalDistanceKm = totalDistanceMiles * 1.6;

        double totalTime = timeFromToVia + timeViaToFinalCity;

        System.out.println("The Total Distance travelled by " + name +
                           " from " + fromCity + " to " + toCity +
                           " via " + viaCity + " is " + totalDistanceKm +
                           " km and the Total Time taken is " + totalTime + " minutes");

        input.close();
    }
}