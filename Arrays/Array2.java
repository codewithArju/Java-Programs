import java.util.Scanner;

public class Array2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Case 1 -> N given elements
        int n = sc.nextInt();
        int arr[] = new int[n];

        // Taking array elements as input
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Printing array elements
        for (int i : arr) {
            System.out.println(i);
        }

        sc.close();
    }
}