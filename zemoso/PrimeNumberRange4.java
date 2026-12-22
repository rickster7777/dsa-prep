import java.util.ArrayList;
import java.util.List;

public class PrimeNumberRange4{

    public static void primeRange(int low, int high){

        for(int i = low; i < high + 1; i++){

            if(isPrime(i)){
                System.out.print(i + " ");
            }

        }
    }
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        primeRange(10, 50);
    }
}



class Solution {

    // Check whether a number is prime
    /*
    Time complexity: O(sqrt n)
    Space complexity: O(1)
    */
    public boolean isPrime(int n) {

        // Step 1: Numbers <= 1 are not prime
        if (n <= 1) {
            return false;
        }

        // Step 2: 2 is prime
        if (n == 2) {
            return true;
        }

        // Step 3: Even numbers greater than 2 are not prime
        if (n % 2 == 0) {
            return false;
        }

        // Step 4: Check odd divisors up to sqrt(n)
        for (int i = 3; i * i <= n; i += 2) {

            if (n % i == 0) {
                return false;
            }
        }

        // Step 5: No divisor found
        return true;
    }

    // Find prime numbers in the range [x, y)
    public List<Integer> primeRange(int x, int y) {

        List<Integer> list = new ArrayList<>();

        for (int i = x; i < y; i++) {

            if (isPrime(i)) {
                list.add(i);
            }
        }

        return list;
    }
    /*
    Let: N = y-x, the number of numbers in the range.
    (y) be the upper bound.

    Time complexity: O(N sqrt y) as a simple upper bound.
    Space complexity: O(P), where P is the number of primes stored in the result.
    This is perfectly reasonable for smaller ranges.
    */
    public static void main(String[] args) {

        Solution solution = new Solution();

        System.out.println(solution.primeRange(1, 20));
    }
}
/*
Scenario	        Best approach
Check one number	Your isPrime()
Find primes in a small range	Your primeRange()
Find all primes up to a large limit	Sieve of Eratosthenes
Find primes in a very large interval	Segmented Sieve
*/