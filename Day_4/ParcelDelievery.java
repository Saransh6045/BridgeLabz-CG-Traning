package Day_4;


import java.util.Scanner;

class ParcelPriority {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int score = 0;

        System.out.print("Fragile (true/false): ");
        boolean fragile = sc.nextBoolean();

        System.out.print("Perishable (true/false): ");
        boolean perishable = sc.nextBoolean();

        System.out.print("Express (true/false): ");
        boolean express = sc.nextBoolean();

        System.out.print("Distance in km: ");
        int distance = sc.nextInt();

        if (fragile) {
            score += 40;
        }

        if (perishable) {
            score += 50;
        }

        if (express) {
            score += 30;
        }

        if (distance > 200) {
            score += 20;
        }

        String tier;

        if (score >= 80) {
            tier = "Tier-1 Urgent";
        }
        else if (score >= 40) {
            tier = "Tier-2 Fast";
        }
        else {
            tier = "Tier-3 Standard";
        }

        System.out.println("Priority Score: " + score
                + " | Tier: " + tier);

        sc.close();
    }
}

