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

        // Case 2 -> Comma-separated values
        System.out.println("Enter comma-separated elements:");

        String input = sc.nextLine();
        String a[] = input.split(",");

        ArrayList<Integer> ar = new ArrayList<>();

        for (String token : a) {
            int num = Integer.parseInt(token.trim());
            ar.add(num);
        }

        System.out.println("ArrayList elements:");

        for (int i : ar) {
            System.out.print(i + " ");
        }

        System.out.println();

        // Case 3 -> Space-separated values
        System.out.println("Enter space-separated elements:");

        String input1 = sc.nextLine();
        String a1[] = input1.split("\\s+");

        ArrayList<Integer> ar1 = new ArrayList<>();

        for (String token : a1) {
            int num = Integer.parseInt(token);
            ar1.add(num);
        }

        System.out.println("ArrayList elements:");

        for (int i : ar1) {
            System.out.print(i + " ");
        }

        System.out.println();

        // Case 4 -> Values with square brackets
        System.out.println("Enter elements with square brackets:");

        String input2 = sc.nextLine();

        if (input2.startsWith("[") && input2.endsWith("]")) {

            String values = input2.substring(1, input2.length() - 1);

            String a2[] = values.split(",");

            ArrayList<Integer> ar2 = new ArrayList<>();

            for (String token : a2) {
                int num = Integer.parseInt(token.trim());
                ar2.add(num);
            }

            System.out.println("ArrayList elements:");

            for (int i : ar2) {
                System.out.print(i + " ");
            }
        }

        sc.close();
    }
}