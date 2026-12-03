import java.util.Scanner;

public class WeeklySalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hours: ");
        int h = sc.nextInt();

        int salary;

        if (h > 40)
            salary = 8000 + (h - 40) * 300;
        else
            salary = h * 200;

        System.out.println("Salary = ₹" + salary);
    }
}
