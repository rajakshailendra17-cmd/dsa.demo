import java.util.*;

public class functions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // whether the binary representation of a number is palindrome or not
        int N = sc.nextInt();
        int originalN = N; // Store the original value of N for later use
        String binary = "";
        while (N > 0) {
            int rem = N % 2;
            binary = new StringBuilder().append(rem).toString() + binary;
            N /= 2;
        }

        String reversed = new StringBuilder(binary).reverse().toString();

        if (binary.equals(reversed) && originalN % 2 != 0) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
        // String binary = Integer.toBinaryString(N);
        // String reversed = new StringBuilder(binary).reverse().toString();
        // if (binary.equals(reversed)) {
        // System.out.println("YES");
        // } else {
        // System.out.println("NO");
        // }
    }
}
// import java.util.*;

// public class functions {
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);
// int N = sc.nextInt(); // number of rows
// for (int i = 1; i <= N; i++) {
// if (i != N) {
// System.out.print(i + " ");
// } else {

// System.out.print(i);
// }
// }
// // print the summation of two numbers
// // int a = sc.nextInt();
// // int b = sc.nextInt();
// // int sum = a + b;
// // System.out.println(sum);
// }
// }