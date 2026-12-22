package Day_4;
import java.util.Scanner;

class CoinChange{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Paid: Rs. ");
        int paid_amt = sc.nextInt();
        
        System.out.print("Ticket Fare: Rs. ");
        int fare = sc.nextInt();
        
        int rem = paid_amt - fare;
        int i = rem;

        int[] count = new int[7];

        while(i>0){
            if(i>=500){
                count[0]++;
                i = i-500;
            }
            else if(i>=200){
                count[1]++;
                i = i-200;
            }
            else if(i>=100){
                count[2]++;
                i = i-100;
            }
            else if(i>=50){
                count[3]++;
                i = i-50;
            }
            else if(i>=10){
                count[4]++;
                i = i-10;
            }
            else if(i>=2){
                count[5]++;
                i = i-2;
            }
            else{
                count[6]++;
                i = i-1;
            }
        }

        System.out.println("Change Owed: Rs. " + rem);
        System.out.println("500 X " + count[0] + "| 200 X " + count[1] + "| 100 X " + count[2] + "| 50 X " + count[3] + "| 10 X " + count[4] + "| 2 X " + count[5] + "| 1 X " + count[6]);
    }
}