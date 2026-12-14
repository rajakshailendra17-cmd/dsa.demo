
import java.util.*;

public class geometry {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long sum = 0;
        long ans = 0;
        for (long i = 1; i <= n; i++) {
            if (sum <= n) {
                sum += i;
            } else {
                ans = i - 2;
                break;
            }

        }
        System.out.println(ans);

    }
}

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
