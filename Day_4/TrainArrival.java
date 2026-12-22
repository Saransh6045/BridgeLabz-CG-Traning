package Day_4;


import java.util.Scanner;

class TrainArrival {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter departure hour: ");
        int hh = sc.nextInt();

        System.out.print("Enter departure minute: ");
        int mm = sc.nextInt();

        System.out.print("Enter travel duration: ");
        int duration = sc.nextInt();

        int total = (hh * 60) + mm + duration;

        int days = total / 1440;

        int remaining = total % 1440;

        int arrivalHour = remaining / 60;
        int arrivalMinute = remaining % 60;

        System.out.printf("Arrival Time: %02d:%02d (+%d day)%n",
                arrivalHour, arrivalMinute, days);

        sc.close();
    }
}

