import java.util.Scanner;

public class RickshawFare {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        double baseFare = 60.0;
        double perKmRate = 30.0;
        double perMinuteRate = 4.0;
        
        System.out.print("Enter distance (in km): ");
        double distance = sc.nextDouble();
        
        System.out.print("Enter time (in minutes): ");
        double time = sc.nextDouble();
        
        System.out.print("Is the customer local? (yes/no): ");
        String localInput = sc.next();
        
        System.out.print("Is it night time? (yes/no): ");
        String nightInput = sc.next();
        
        boolean isLocal = localInput.equalsIgnoreCase("yes") ? true : false;
        boolean isNight = nightInput.equalsIgnoreCase("yes") ? true : false;
        
        double fare = baseFare + (distance * perKmRate) + (time * perMinuteRate);
        
        fare = (isLocal && distance > 6) ? fare * 0.90 : fare;
        
        fare = isNight ? fare * 1.15 : fare;
        
        System.out.printf("\nFinal Fare: Rs. %.0f\n", fare);
        
        sc.close();
    }
}