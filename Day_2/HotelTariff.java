package Day_2;
import java.util.Scanner;

public class HotelTariff {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char room = sc.next().toUpperCase().charAt(0);
        int nights = sc.nextInt();

        boolean peakSeason = sc.next().equalsIgnoreCase("Yes");
        boolean weekend = sc.next().equalsIgnoreCase("Yes");
        boolean breakfast = sc.next().equalsIgnoreCase("Yes");

        double baseRate = 0;

        // select the type of room (S,D,U) with the help of switch case
        switch (room) {
            case 'S':
                baseRate = 2500;
                break;
            case 'D':
                baseRate = 4000;
                break;
            case 'U':
                baseRate = 7000;
                break;
            default:
                System.out.println("Invalid Room Type");
                sc.close();
                return;
        }

        // Check peak season or not
        if (peakSeason) {
            baseRate += baseRate * 0.25;
        }

        // Add weekend and breakfast charges
        double nightlyRate = baseRate;

        if (weekend) {
            nightlyRate += 500;
        }

        if (breakfast) {
            nightlyRate += 350;
        }

        // Calculate total bill
        double total = nightlyRate * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", nightlyRate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, total);

        sc.close();
    }
}

