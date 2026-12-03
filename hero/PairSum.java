import java.util.Scanner;

class PairSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter target: ");
        int target = sc.nextInt();

        boolean[] used = new boolean[n];

        for (int i = 0; i < n; i++) {

            if (used[i])
                continue;

            for (int j = i + 1; j < n; j++) {

                if (!used[j] && a[i] + a[j] == target) {
                    System.out.println("(" + a[i] + ", " + a[j] + ")");
                    used[i] = true;
                    used[j] = true;
                    break;
                }
            }
        }
    }
}