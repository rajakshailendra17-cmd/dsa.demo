import java.util.*;

public class geometry {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        // print yes if the given no. is power of 2 else print no
        long n = sc.nextLong();
        if (n > 0 && (n & (n - 1)) == 0) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
