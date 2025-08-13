public class fibo {
    public static void main(String[] args) {
        int a = 0, b = 1, c = 0, n = 5;
        System.out.print("Fibonacci Series up to " + n + " terms:");
        System.out.println(a + " " + b);
        for (int i = 2; i <= n; i++) {
            c = a + b;
            System.out.print(" " + c);
            a = b;
            b = c;
        }
    }
}