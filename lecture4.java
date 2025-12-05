import java.util.*;
public class lecture4 {
    public static void main(String args[]) {
        boolean isPrime = true;
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n <= 0 || n == 1) {
            System.out.print(n + " is Not a prime number");
        } else {
            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    isPrime = false;
                }

            }
        }
        if (isPrime == true) {
            System.out.println(n + " is a Prime Number");
        } else {
            System.out.println(n + " is Not a Prime Number");
        }
    }
}



