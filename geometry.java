
import java.util.*;

public class geometry {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();

        boolean isPrime = true;

        if (n < 2) {
            isPrime = false;
        } else {
            for (long i = 2; i * i <= n; i++) {
                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}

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
