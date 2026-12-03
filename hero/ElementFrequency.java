import java.util.Scanner;

class ElementFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {

            boolean already = false;

            for (int j = 0; j < i; j++) {
                if (a[i] == a[j]) {
                    already = true;
                    break;
                }
            }

            if (already)
                continue;

            int count = 0;

            for (int j = 0; j < n; j++) {
                if (a[i] == a[j]) {
                    count++;
                }
            }

            System.out.println(a[i] + " -> " + count + " times");
        }
    }
}