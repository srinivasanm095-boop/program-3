
import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args)
    {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter principle : ");
        double p = sc.nextDouble();
        System.out.println("Enter time : ");
        double t = sc.nextDouble();
        System.out.println("Enter rate : ");
        double r = sc.nextDouble();

        double interest = (p*t*r)/100;
        double total = p + interest;

        System.out.println(interest);
        System.out.println(total);

    }
}
