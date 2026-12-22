//1, 1, 2, 3, 5, 8


public class Fib {

    public static int factorial(int n){
        if (n == 1) {
            return 1;
        }

        return n * factorial(n - 1);
    }

    public static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        int n = 2;

        System.out.println(factorial(n));
        System.out.println(fibonacci(n));

    }
}
