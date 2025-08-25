import java.util.Scanner;

public class q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter time in hours (0-23): ");
        int time = sc.nextInt();
        if (time >= 5 && time < 12) {
            System.out.println("Good Morning");
        } else {
            System.out.println("Not morning time.");
        }
    }
}
