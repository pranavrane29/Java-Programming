import java.io.*;

class Array_Demo1 {
    public static void main(String[] args) throws IOException {
        int[][] ar = new int[4][3];
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter 12 elements for a 4 × 3 array:");

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 3; j++) {
                ar[i][j] = Integer.parseInt(br.readLine());
            }
        }

        System.out.println("Array elements are:");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(ar[i][j] + " ");
            }
            System.out.println();
        }
    }
}