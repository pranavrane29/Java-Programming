import java.io.*;

class Array_Demo {
    public static void main(String[] args) throws IOException {
        int[] ar = new int[5];
        int x = ar.length;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter 5 elements for the array:");

        for (int i = 0; i < x; i++) {
            ar[i] = Integer.parseInt(br.readLine());
        }

        System.out.println("Array elements are:");
        for (int i = 0; i < x; i++) {
            System.out.println(ar[i]);
        }
    }
}