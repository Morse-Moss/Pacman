package test.map;

import java.io.*;

public class XYNumReadApplication {
    public static void main(String[] args) throws IOException {
        // 字符流
        BufferedReader br = new BufferedReader(new FileReader("map/01_introduction2.txt"));
        int xNum = 0;
        int yNum = 0;
        String line = null;
        while ((line = br.readLine()) != null){
            yNum++;
            xNum = line.length();
        }
        System.out.println("xNum = " + xNum);
        System.out.println("yNum = " + yNum);
    }
}
