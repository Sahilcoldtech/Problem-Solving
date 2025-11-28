public class Fibonnaci {
    public void printFib(int n) {
        int a = 0;
        int b = 1;
        System.out.println(a + " " + b + "b");
        for (int i = 2; i < n; i++) {
            int c = a + b;
            System.out.println(c + " ");
            a = b;
            b = c;
        }
        System.out.println();

    }
}
/*
 * What is Fibonnachi
 * 0 1 1 2 3 5 8 13 ...
 * 
 */