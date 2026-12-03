import java.util.Scanner;

class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int pin = 1234;
        int attempts = 3;

        while (attempts > 0) {
            System.out.print("Enter PIN: ");
            int entered = sc.nextInt();

            if (entered == pin) {
                System.out.println("Access Granted");
                break;
            } else {
                attempts--;
                System.out.println("Incorrect PIN");
                System.out.println("Remaining attempts: " + attempts);
            }
        }

        if (attempts == 0) {
            System.out.println("Account Temporarily Locked");
        }
    }
}