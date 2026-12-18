import java.util.*;

public class geometry {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();
        double Area = 0;
        boolean value = false;
        if (((A + B) > C) && ((B + C) > A) && ((C + A) > B)) {
            System.out.println("Valid");
            value = true;
        } else {
            System.out.println("Invalid");
        }
        if (value) {
            double s = (A + B + C) / 2;
            Area = Math.sqrt(s * (s - A) * (s - B) * (s - C));
            System.out.printf("%.6f", Area);
        }

        sc.close();
    }
}
// import java.util.*;

// public class geometry {
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);

// int x1 = sc.nextInt();
// int y1 = sc.nextInt();
// int x2 = sc.nextInt();
// int y2 = sc.nextInt();
// double dist = Math.sqrt(Math.pow(y2 - y1, 2) + Math.pow(x2 - x1, 2));
// System.out.printf("%.9f", dist);

// sc.close();
// }
// }

// import java.util.*;

// public class geometry {
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);

// long a = sc.nextLong();
// long b = sc.nextLong();
// long m = sc.nextLong();

// long ans = 1;

// for (long i = a; i <= b; i++) {
// ans = (ans * i) % m;
// }

// System.out.println(ans);

// sc.close();
// }
// }

// import java.util.*;

// public class geometry {
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);

// int n = sc.nextInt();

// double sum = 0;

// for (int i = 1; i <= n; i++) {
// sum += Math.log10(i);
// }

// int count = (int) Math.floor(sum) + 1;

// System.out.println("Number of digits of " + n + "! is " + count);

// sc.close();
// }
// }

// import java.util.*;
// import java.math.BigInteger;

// public class geometry {

// public static BigInteger fact(int f) {
// BigInteger fac = BigInteger.ONE;

// for (int i = 1; i <= f; i++) {
// fac = fac.multiply(BigInteger.valueOf(i));
// }

// return fac;
// }

// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);

// int n = sc.nextInt();

// BigInteger X = fact(n);

// int count = X.toString().length();

// System.out.println("Number of digits of " + n + "! is " + count);

// sc.close();
// }
// }

// import java.util.*;
// import java.math.BigInteger;

// public class geometry {
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);

// BigInteger n = sc.nextBigInteger();
// BigInteger x = BigInteger.valueOf(9999);

// System.out.println(n.add(x));
// System.out.println(n.multiply(x));

// sc.close();
// }
// }

// import java.util.*;
// import java.math.BigInteger;

// public class geometry {
// public static void main(String[] args) {

// Scanner sc = new Scanner(System.in);

// int type = sc.nextInt();
// String n = sc.next();
// int b = sc.nextInt();

// if (type == 1) {

// // Convert base B to decimal
// BigInteger result = new BigInteger(n, b);

// System.out.println(result);

// } else {

// // Convert decimal to base B
// BigInteger num = new BigInteger(n);

// String result = num.toString(b);

// System.out.println(result.toUpperCase());
// }

// sc.close();
// }
// }

// import java.util.*;
// import java.math.BigInteger;

// public class geometry {
// public static void main(String[] args) {

// Scanner sc = new Scanner(System.in);

// BigInteger N = sc.nextBigInteger();
// BigInteger X = sc.nextBigInteger();

// if (N.remainder(X).equals(BigInteger.ZERO)) {
// System.out.println("YES");
// } else {
// System.out.println("NO");
// }
// }
// }

// import java.util.*;

// public class geometry {
// public static void main(String[] args) {

// Scanner sc = new Scanner(System.in);

// int n = sc.nextInt();

// for (int i = 0; i < n; i++) {

// long num = 1;

// for (int j = 0; j <= i; j++) {

// System.out.print(num + " ");

// num = num * (i - j) / (j + 1);
// }

// System.out.println();
// }
// }
// }

// import java.util.*;

// public class geometry {
// public static long fact(int n) {
// long fac = 1;
// if (n == 0) {
// return 1;
// } else {
// for (int i = 1; i <= n; i++) {
// fac = fac * i;
// }
// return fac;
// }
// }

// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);
// // print pascal triangle.
// int n = sc.nextInt();
// for (int i = 0; i < n; i++) {
// for (int j = 0; j <= i; j++) {
// if (j == 0 || j == i) {
// System.out.print("1 ");
// } else {
// System.out.print((int) ((fact(i) / (fact(j) * fact(i - j)))) + " ");
// }
// }
// System.out.println();
// }

// }
// }

// import java.util.*;

// public class geometry {

// public static long fact(int n) {
// long f = 1;

// for (int i = 1; i <= n; i++) {
// f = f * i;
// }

// return f;
// }

// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);

// int n = sc.nextInt();
// int r = sc.nextInt();

// long ncr = fact(n) / (fact(r) * fact(n - r));

// long npr = fact(n) / fact(n - r);

// System.out.println(ncr + " " + npr);
// }
// }

// import java.util.*;

// public class geometry {
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);

// int n = sc.nextInt();

// boolean first = true;

// for (int i = 2; i <= n / i; i++) {

// if (n % i == 0) {
// int count = 0;

// while (n % i == 0) {
// count++;
// n = n / i;
// }

// if (!first) {
// System.out.print("*");
// }

// System.out.print("(" + i + "^" + count + ")");
// first = false;
// }
// }

// // If n is greater than 1, it is also a prime factor.
// if (n > 1) {
// if (!first) {
// System.out.print("*");
// }

// System.out.print("(" + n + "^1)");
// }
// }
// }

// import java.util.*;

// public class geometry {
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);

// long a = sc.nextLong();
// long b = sc.nextLong();
// long x = sc.nextLong();

// long start = Math.min(a, b);
// long end = Math.max(a, b);

// // Find first and last numbers divisible by x
// long first = ((start + x - 1) / x) * x;
// long last = (end / x) * x;

// if (first > last) {
// System.out.println(0);
// } else {
// long n = (last - first) / x + 1;

// // Sum of arithmetic progression
// long sum = n * (first + last) / 2;

// System.out.println(sum);
// }
// }
// }
// import java.util.*;

// public class geometry {

// public static long gcd(long a, long b) {
// while (b != 0) {
// long temp = b;
// b = a % b;
// a = temp;
// }
// return a;
// }

// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);

// long a = sc.nextLong();
// long b = sc.nextLong();

// long gcd = gcd(a, b);
// long lcm = (a / gcd) * b;

// System.out.println(gcd + " " + lcm);
// }
// }

// import java.util.*;

// public class geometry {
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);
// // print GCD AND LCM of two numbers
// long a = sc.nextLong();
// long b = sc.nextLong();
// long gcd = 1;
// long diff = Math.abs(a - b);
// if (diff == 0) {
// gcd = a;
// } else if (a % diff == 0 && b % diff == 0) {
// gcd = diff;
// } else {
// for (long i = 1; i <= Math.sqrt(diff); i++) {
// if (diff % i == 0) {
// long divisor1 = i;
// long divisor2 = diff / i;
// long maxDivisor = Math.max(divisor1, divisor2);
// if (a % maxDivisor == 0 && b % maxDivisor == 0) {
// gcd = Math.max(gcd, maxDivisor);
// }
// }
// }
// }

// // Calculate GCD
// for (long i = 1; i <= Math.min(a, b); i++) {
// if (a % i == 0 && b % i == 0) {
// gcd = i;
// }
// }

// // Calculate LCM
// long lcm = (a * b) / gcd;

// System.out.print(gcd + " ");
// System.out.print(lcm);
// }
// }

// import java.util.*;

// public class geometry {
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);
// // if i is the divisor of n then n/i is also the divisor of n.

// long n = sc.nextLong();
// long sum = 0;

// for (long i = 1; i <= n / i; i++) {
// if (n % i == 0) {
// sum += i;

// if (i != n / i) {
// sum += n / i;
// }
// }
// }

// System.out.println(sum);
// }
// }

// import java.util.*;

// public class geometry {
// public static void main(String args[]) {
// Scanner sc = new Scanner(System.in);
// // perform multiplication of matrix
// // enter the number of rows and columns of first matrix

// int r1 = sc.nextInt();
// int c1 = sc.nextInt();
// int[][] matrix1 = new int[r1][c1];
// for (int i = 0; i < r1; i++) {
// for (int j = 0; j < c1; j++) {
// matrix1[i][j] = sc.nextInt();
// }
// }
// // enter the number of rows and columns of second matrix

// int r2 = sc.nextInt();
// int c2 = sc.nextInt();
// int[][] matrix2 = new int[r2][c2];
// for (int i = 0; i < r2; i++) {
// for (int j = 0; j < c2; j++) {
// matrix2[i][j] = sc.nextInt();
// }
// }

// int[][] result = new int[r1][c2];

// if (c1 != r2) {

// return;
// }

// // Matrix multiplication
// for (int i = 0; i < r1; i++) {
// for (int j = 0; j < c2; j++) {
// for (int k = 0; k < c1; k++) {
// result[i][j] += matrix1[i][k] * matrix2[k][j];
// }
// }
// }

// for (int i = 0; i < r1; i++) {
// for (int j = 0; j < c2; j++) {
// System.out.print(result[i][j] + " ");
// }
// System.out.println();
// }
// }
// }

// import java.util.*;

// public class geometry {
// public static void main(String args[]) {
// Scanner sc = new Scanner(System.in);

// long a = sc.nextLong();
// long b = sc.nextLong();

// long start = Math.min(a, b);
// long end = Math.max(a, b);

// // Sum of all numbers
// long n = end - start + 1;
// long sum = n * (start + end) / 2;

// // Sum of even numbers
// long firstEven = start;
// if (firstEven % 2 != 0) {
// firstEven++;
// }

// long lastEven = end;
// if (lastEven % 2 != 0) {
// lastEven--;
// }

// long even = 0;

// if (firstEven <= lastEven) {
// long countEven = (lastEven - firstEven) / 2 + 1;
// even = countEven * (firstEven + lastEven) / 2;
// }

// // Sum of odd numbers
// long firstOdd = start;
// if (firstOdd % 2 == 0) {
// firstOdd++;
// }

// long lastOdd = end;
// if (lastOdd % 2 == 0) {
// lastOdd--;
// }

// long odd = 0;

// if (firstOdd <= lastOdd) {
// long countOdd = (lastOdd - firstOdd) / 2 + 1;
// odd = countOdd * (firstOdd + lastOdd) / 2;
// }

// System.out.println(sum);
// System.out.println(even);
// System.out.println(odd);
// }
// }

// import java.util.*;

// public class geometry {
// public static void main(String args[]) {
// Scanner sc = new Scanner(System.in);

// long n = sc.nextLong();

// boolean isPrime = true;

// if (n < 2) {
// isPrime = false;
// } else {
// for (long i = 2; i * i <= n; i++) {
// if (n % i == 0) {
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

// public class geometry {
// public static void main(String args[]) {
// Scanner sc = new Scanner(System.in);
// // print yes if the given no. is power of 2 else print no
// long n = sc.nextLong();
// if (n > 0 && (n & (n - 1)) == 0) {
// System.out.println("YES");
// } else {
// System.out.println("NO");
// }
// }
// }
