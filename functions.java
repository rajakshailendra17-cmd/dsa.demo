import java.util.*;

public class functions {
    static void printChar(int N, char ch) {
        for (int j = 1; j <= N; j++) {
            if (j != N) {
                System.out.print(ch + " ");
            } else {
                System.out.print(ch);
            }

        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        for (int i = 0; i < T; i++) {
            int N = sc.nextInt();
            char ch = sc.next().charAt(0);
            printChar(N, ch);
        }

    }
}
// import java.util.*;

// public class functions {

// int max(int[] arr) {
// int max = arr[0];
// for (int i = 1; i < arr.length; i++) {
// if (arr[i] > max) {
// max = arr[i];
// }
// }
// return max;
// }

// int min(int[] arr) {
// int min = arr[0];
// for (int i = 1; i < arr.length; i++) {
// if (arr[i] < min) {
// min = arr[i];
// }
// }
// return min;
// }

// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);
// int n = sc.nextInt();
// int[] arr = new int[n];
// for (int i = 0; i < n; i++) {
// arr[i] = sc.nextInt();
// }
// functions f = new functions();
// System.out.println(f.min(arr) + " " + f.max(arr));

// }
// }

// import java.util.*;

// public class functions {
// // Function to calculate the equation
// static long calculate(int x, int n) {
// long sum = -1;

// for (int i = 0; i <= n; i += 2) {
// sum = sum + (long) Math.pow(x, i);
// }

// return sum;
// }

// public static void main(String[] args) {

// Scanner sc = new Scanner(System.in);

// int x = sc.nextInt();
// int n = sc.nextInt();

// System.out.println(calculate(x, n));
// }
// }

// import java.util.*;

// public class functions {
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);
// // print no. after swapping those two numbers
// int a = sc.nextInt();
// int b = sc.nextInt();
// swap(a, b);
// }

// public static void swap(int a, int b) {
// int temp = a;
// a = b;
// b = temp;
// System.out.println(a + " " + b);

// }
// }
// import java.util.*;

// public class functions {
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);
// // check whether the number is prime or not
// int T = sc.nextInt();
// for (int t = 0; t < T; t++) {
// checkPrime(sc);
// }
// }

// public static void checkPrime(Scanner sc) {
// int N = sc.nextInt();
// boolean isPrime = true;
// if (N <= 1) {
// isPrime = false;
// } else {
// for (int i = 2; i <= Math.sqrt(N); i++) {
// if (N % i == 0) {
// isPrime = false;
// break;
// }
// }
// }
// if (isPrime) {
// System.out.println("YES");
// } else {
// System.out.println("NO");
// }
// }
// }
// import java.util.*;

// public class functions {
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);
// // whether the binary representation of a number is palindrome or not
// int N = sc.nextInt();
// int originalN = N; // Store the original value of N for later use
// String binary = "";
// while (N > 0) {
// int rem = N % 2;
// binary = new StringBuilder().append(rem).toString() + binary;
// N /= 2;
// }

// String reversed = new StringBuilder(binary).reverse().toString();

// if (binary.equals(reversed) && originalN % 2 != 0) {
// System.out.println("YES");
// } else {
// System.out.println("NO");
// }
// // String binary = Integer.toBinaryString(N);
// // String reversed = new StringBuilder(binary).reverse().toString();
// // if (binary.equals(reversed)) {
// // System.out.println("YES");
// // } else {
// // System.out.println("NO");
// // }
// }
// }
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