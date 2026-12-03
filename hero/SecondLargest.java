import java.util.Scanner;

class SecondLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int largest = a[0];

        for (int i = 1; i < n; i++) {
            if (a[i] > largest) {
                largest = a[i];
            }
        }

        int second = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (a[i] != largest && a[i] > second) {
                second = a[i];
            }
        }

        System.out.println("Second largest = " + second);
    }
}