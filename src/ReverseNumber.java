public class ReverseNumber {
    public int reverse(int n) {
        int rev = 0;
        while (n > 0) {
            rev = rev * 10 + n % 10; // rev= 4 // 4x10=40 + 3=43=432 =4321
            n = n / 10; // 1234/10= 123 //123/10= 12 //1//0
        }
        return rev;
    }
}
