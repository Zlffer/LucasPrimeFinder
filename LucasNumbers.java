import java.math.BigInteger;

// class for counting terms and outputting prime terms of hatch numbers
public class LucasNumbers {
    //method for deriving a term and calculating the next one
    public static void print(int n) {

        System.out.println("Prime numbers:");

        BigInteger a = BigInteger.valueOf(2);
        if (isPrime(a)) {
            System.out.println("L0 = " + a);
        }

        if (n == 1) return;

        BigInteger b = BigInteger.valueOf(1);
        if (isPrime(b)) {
            System.out.println("L1 = " + b);
        }

        if (n == 2) return;

        for (int i = 2; i < n; i++) {
            BigInteger c = a.add(b);
            if (isPrime(c)) {
                System.out.println("L" + i + " = " + c);
            }
            a = b;
            b = c;
        }
    }

    // method for recognizing a prime number
    private static boolean isPrime(BigInteger num) {
        return num.isProbablePrime(20);
    }
}
