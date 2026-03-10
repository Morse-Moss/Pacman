package test;

/**
 * 斐波那契数列
 * 递归算法 Recursion
 */
public class RabbitApplication {
    public static void main(String[] args) {
        int i = fibonacci(10);
        // 0+1+1+2+3+5+8+13+21+34+55
        System.out.println(i);
    }

    public static int fibonacci(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

}
