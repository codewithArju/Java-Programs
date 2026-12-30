public class Array {
    public static void main(String[] args) {
        int[] rollnum = new int[3];

        rollnum[0] = 101;
        rollnum[1] = 102;
        rollnum[2] = 103;

        for (int i = 0; i < rollnum.length; i++) {
            System.out.println(rollnum[i]);
        }

        System.out.println("Array Length: " + rollnum.length);
    }
}