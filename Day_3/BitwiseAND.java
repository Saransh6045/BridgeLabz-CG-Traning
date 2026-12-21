package Day_3;

import java.util.Scanner;

public class BitwiseAND {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Permission Code: ");
        int code = sc.nextInt();

        System.out.println("Code " + code + " -> View: "
                + (((code & 1) == 1) ? "Yes" : "No")
                + " | Edit: "
                + (((code & 2) == 2) ? "Yes" : "No")
                + " | Delete: "
                + (((code & 4) == 4) ? "Yes" : "No"));
    }
}
