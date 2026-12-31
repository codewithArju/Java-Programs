import java.util.ArrayList;
import java.util.Scanner;

public class Array2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Case 1 -> Size is known
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter " + n + " elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Array elements:");

        for (int i : arr) {
            System.out.print(i + " ");
        }

        System.out.println();

        // Consume leftover newline
        sc.nextLine();

        // Case 2 -> Size is unknown
        System.out.println("Enter comma-separated elements:");

        String input = sc.nextLine();
        String a[] = input.split(",");

        ArrayList<Integer> ar = new ArrayList<>();

        for (String token : a) {
            int num = Integer.parseInt(token);
            ar.add(num);
        }

        System.out.println("ArrayList elements:");

        for (int i : ar) {
            System.out.print(i + " ");
        }

        // Consume leftover newline
        sc.nextLine();
        
    }
}