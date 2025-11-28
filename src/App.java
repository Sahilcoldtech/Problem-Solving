import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        // Prime prime = new Prime();
        // Factorial factor = new Factorial();
        // // Fibonnaci fib = new Fibonnaci();
        // ReverseNumber rev = new ReverseNumber();
        // SumOfDigits sum = new SumOfDigits();
        CountDigits counts = new CountDigits();

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        // System.out.println("Prime: " + prime.isPrime(n));
        // System.out.println("Factorial: " + factor.fact(n));
        // System.out.print("Fibonacci: ");
        // fib.printFib(n);
        // System.out.println("Reverse No: " + rev.reverse(n));
        // System.out.println("Sum of digits: " + sum.sums(n));
        System.out.println(counts.count(n));
        sc.close();
    }
}
