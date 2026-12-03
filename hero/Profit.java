import java.util.Scanner;

public class Profit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Cost Price: ");
        double costPrice = sc.nextDouble();

        System.out.print("Enter Profit Percentage: ");
        double profit = sc.nextDouble();

        double sellingPrice = costPrice + (costPrice * profit / 100);

        System.out.println("Selling Price = " + sellingPrice);
    }
}

