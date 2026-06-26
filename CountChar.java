import java.io.*;

class CountChar {
    public static void main(String[] args) throws IOException {
        String st;
        char ch, comp;
        int count = 0;

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter a string:");
        st = br.readLine();

        System.out.println("Enter character to count the occurrence:");
        ch = (char) br.read();

        for (int i = 0; i < st.length(); i++) {
            comp = st.charAt(i);
            if (comp == ch) {
                count++;
            }
        }

        System.out.println(ch + " occurred: " + count + " times.");
    }
}