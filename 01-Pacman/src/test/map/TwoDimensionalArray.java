package test.map;

/**
 * 二维数组
 */
public class TwoDimensionalArray {

    public static void main(String[] args) {
        String word = "hello\nworld";
        char[] chars = word.toCharArray(); // 数组用长度，集合类用大小
        for (char aChar : chars) {
            System.out.println(aChar);
        }
        // 如果是多行字符串可以考虑使用二维数组来保存信息
        // a b c
        // d e f
        // g h i
        // j k l
        // 想要使用二维数组来保存信息 ,二维数组中存储的信息量 [x][y] = x*y
        // 取出k这个值 arr[3][1]
        String[][] arr = new String[4][3];
        arr[0][0] = "a";
        arr[0][1] = "b";
        arr[0][2] = "c";
        arr[1][0] = "d";
        arr[1][1] = "e";
        arr[1][2] = "f";
        arr[2][0] = "g";
        arr[2][1] = "h";
        arr[2][2] = "i";
        arr[3][0] = "j";
        arr[3][1] = "k";
        arr[3][2] = "l";








    }
}
