
import java.util.*;

public class functions {

    // 1. Find maximum number
    static int max(int arr[], int n) {
        int maximum = arr[0];

        for (int i = 1; i < n; i++) {
            if (arr[i] > maximum) {
                maximum = arr[i];
            }
        }
        return maximum;
    }

    // 2. Find minimum number
    static int min(int arr[], int n) {
        int minimum = arr[0];

        for (int i = 1; i < n; i++) {
            if (arr[i] < minimum) {
                minimum = arr[i];
            }
        }
        return minimum;
    }

    // 3. Count prime numbers
    static int countPrime(int arr[], int n) {
        int count = 0;

        for (int i = 0; i < n; i++) {
            int flag = 0;

            if (arr[i] > 1) {
                for (int j = 2; j * j <= arr[i]; j++) {
                    if (arr[i] % j == 0) {
                        flag = 1;
                        break;
                    }
                }

                if (flag == 0) {
                    count++;
                }
            }
        }
        return count;
    }

    // 4. Count palindrome numbers
    static int countPalindrome(int arr[], int n) {
        int count = 0;

        for (int i = 0; i < n; i++) {
            int num = arr[i];
            int original = num;
            int reverse = 0;

            while (num > 0) {
                int digit = num % 10;
                reverse = reverse * 10 + digit;
                num = num / 10;
            }

            if (original == reverse) {
                count++;
            }
        }
        return count;
    }

    // 5. Number having maximum divisors
    static int countmaxdivisors(int arr[], int n) {
        int maxDivisors = 0;
        int D = 0;

        for (int i = 0; i < n; i++) {
            int count = 0;

            for (int j = 1; j <= arr[i]; j++) {
                if (arr[i] % j == 0) {
                    count++;
                }
            }

            if (count > maxDivisors) {
                maxDivisors = count;
                D = arr[i];
            }

            // If divisor counts are equal, choose larger number
            else if (count == maxDivisors && arr[i] > D) {
                D = arr[i];
            }
        }

        return D;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int arr[] = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("The maximum number : " + max(arr, n));
        System.out.println("The minimum number : " + min(arr, n));
        System.out.println("The number of prime numbers : " + countPrime(arr, n));
        System.out.println("The number of palindrome numbers : " + countPalindrome(arr, n));
        System.out.println("The number that has the maximum number of divisors : " + countmaxdivisors(arr, n));

        sc.close();
    }
}

// import java.util.*;

// public class functions {
// // shift all zeros to the end of the array
// static void shiftZeros(int[] arr, int n) {
// int count = 0;
// for (int i = 0; i < n; i++) {
// if (arr[i] != 0) {
// arr[count++] = arr[i];
// }
// }

// while (count < n) {
// arr[count++] = 0;
// }
// }

// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);

// int N = sc.nextInt();
// int[] arr = new int[N];
// for (int i = 0; i < N; i++) {
// arr[i] = sc.nextInt();
// }
// shiftZeros(arr, N);
// for (int i = 0; i < N; i++) {
// System.out.print(arr[i] + " ");
// }

// sc.close();
// }
// }
// import java.util.*;

// public class functions {

// static int countDistinct(int arr[], int n) {
// int count = 0;

// for (int i = 0; i < n; i++) {
// int flag = 0;

// for (int j = 0; j < i; j++) {
// if (arr[i] == arr[j]) {
// flag = 1;
// break;
// }
// }

// if (flag == 0) {
// count++;
// }
// }

// return count;
// }

// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);

// int n = sc.nextInt();

// int arr[] = new int[n];

// for (int i = 0; i < n; i++) {
// arr[i] = sc.nextInt();
// }

// System.out.println(countDistinct(arr, n));

// sc.close();
// }
// }

// import java.util.Scanner;

// public class functions {
// static void mergeArrays(int[] A, int[] B, int[] C, int N) {

// // Print a new array C that holds the concatenation of array B followed by
// array
// // A
// for (int i = 0; i < N; i++) {
// C[i] = B[i];
// }
// for (int i = 0; i < N; i++) {
// C[i + N] = A[i];
// }
// }

// public static void main(String[] args) {

// Scanner sc = new Scanner(System.in);

// int N = sc.nextInt();
// int[] A = new int[N];
// int[] B = new int[N];
// int[] C = new int[2 * N];
// for (int i = 0; i < N; i++) {
// A[i] = sc.nextInt();
// }
// for (int i = 0; i < N; i++) {
// B[i] = sc.nextInt();
// }
// mergeArrays(A, B, C, N);
// for (int i = 0; i < 2 * N; i++) {
// System.out.print(C[i] + " ");
// }

// }
// }
// import java.util.Scanner;

// public class functions {

// // Function to shift array elements right k times
// static void shiftRight(int[] a, int n, int k) {

// k = k % n;

// for (int j = 0; j < k; j++) {

// int last = a[n - 1];

// for (int i = n - 1; i > 0; i--) {
// a[i] = a[i - 1];
// }

// a[0] = last;
// }
// }

// public static void main(String[] args) {

// Scanner sc = new Scanner(System.in);

// int n = sc.nextInt();
// int k = sc.nextInt();

// int[] a = new int[n];

// for (int i = 0; i < n; i++) {
// a[i] = sc.nextInt();
// }

// shiftRight(a, n, k);

// for (int i = 0; i < n; i++) {
// System.out.print(a[i] + " ");
// }

// sc.close();
// }
// }

// import java.util.*;

// public class functions {
// static double average(double[] arr) {
// double sum = 0;
// for (int i = 0; i < arr.length; i++) {
// sum += arr[i];
// }
// // return the value with 7 decimal places
// return Math.round((sum / arr.length) * 10000000.0) / 10000000.0;
// }

// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);
// int N = sc.nextInt();
// double[] arr = new double[N];
// for (int i = 0; i < N; i++) {
// arr[i] = sc.nextDouble();
// }
// System.out.println(average(arr));
// }
// }
// import java.util.*;

// public class functions {
// static void swaprow(int[][] arr, int X, int Y, int N) {
// for (int i = 0; i < N; i++) {

// if (i == X - 1) {
// for (int j = 0; j < N; j++) {
// int temp = arr[X - 1][j];
// arr[X - 1][j] = arr[Y - 1][j];
// arr[Y - 1][j] = temp;
// }
// }
// }

// }

// static void swapcol(int[][] arr, int X, int Y, int N) {

// for (int j = 0; j < N; j++) {
// if (j == X - 1) {
// for (int i = 0; i < N; i++) {
// int temp = arr[i][X - 1];
// arr[i][X - 1] = arr[i][Y - 1];
// arr[i][Y - 1] = temp;
// }
// }
// }
// }

// static void printMatrix(int[][] arr, int N) {
// for (int i = 0; i < N; i++) {
// for (int j = 0; j < N; j++) {
// System.out.print(arr[i][j] + " ");
// }
// System.out.println();
// }
// }

// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);
// int N = sc.nextInt(); // number of rows AND columns
// int X = sc.nextInt();
// int Y = sc.nextInt();
// int[][] arr = new int[N][N];
// for (int i = 0; i < N; i++) {
// for (int j = 0; j < N; j++) {
// arr[i][j] = sc.nextInt();
// }
// }

// swaprow(arr, X, Y, N);
// swapcol(arr, X, Y, N);
// printMatrix(arr, N);
// }
// }

// import java.util.*;

// public class functions {
// static void printChar(int N, char ch) {
// for (int j = 1; j <= N; j++) {
// if (j != N) {
// System.out.print(ch + " ");
// } else {
// System.out.print(ch);
// }

// }
// System.out.println();
// }

// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);
// int T = sc.nextInt();
// for (int i = 0; i < T; i++) {
// int N = sc.nextInt();
// char ch = sc.next().charAt(0);
// printChar(N, ch);
// }

// }
// }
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