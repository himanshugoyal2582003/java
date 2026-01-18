import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = scan.nextInt();
        }

        int total = scan.nextInt();

        int diff = Integer.MAX_VALUE;
        int one = 0, two = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] + arr[j] == total) {
                    int d = Math.abs(arr[i] - arr[j]);
                    if (d < diff) {
                        diff = d;
                        one = Math.min(arr[i], arr[j]);
                        two = Math.max(arr[i], arr[j]);
                    }
                }
            }
        }

        System.out.println(
            "Deepak should buy roses whose prices are " + one + " and " + two + "."
        );
    }
}