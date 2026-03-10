package test.linkedlist;

import java.util.LinkedList;

public class LinkedListApplication {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();

        // 把它当做是队列来使用
        // 入列
        /*list.offer("张三");
        list.offer("李四");
        list.offer("王五");
        list.offer("赵六");

        // 出列
        System.out.println(list.poll());
        System.out.println(list.poll());
        System.out.println(list.poll());
        System.out.println(list.poll());*/


        // 当做是栈来使用
        // 入栈
        list.push("张三");
        list.push("李四");
        list.push("王五");
        list.push("赵六");

        // 出栈
        System.out.println(list.pop());
        System.out.println(list.pop());
        System.out.println(list.pop());
        System.out.println(list.pop());

    }
}
