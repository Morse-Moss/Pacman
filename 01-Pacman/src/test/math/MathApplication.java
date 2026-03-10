package test.math;

public class MathApplication {
    public static void main(String[] args) {
        // 绝对值 Math.abs
        int abs1 = Math.abs(-5);
        int abs2 = Math.abs(3);
        System.out.println("abs1 = " + abs1);
        System.out.println("abs2 = " + abs2);

        // 求平方
        double pow1 = Math.pow(4, 2);// 4的平方
        double pow2 = Math.pow(4, 3);// 4的立方
        double pow3 = Math.pow(3, 2);// 3的平方

        System.out.println("pow1 = " + pow1);
        System.out.println("pow2 = " + pow2);
        System.out.println("pow3 = " + pow3);

        // 开根号
        double sqrt = Math.sqrt(25);
        System.out.println("sqrt = " + sqrt);
    }
}
