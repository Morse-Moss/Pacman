package test.oop;

public class OOPApplication {
    public static void main(String[] args) {
        Person person = new Person("张三", 18, "男", 160,
                120, "zhangsan@cskaoyan.com", "18675730267",
                "武汉软件新城", "唱跳RAP、篮球");

        // person对象是一系列信息的载体呢
        String name = person.getName();
        String hobby = person.getHobby();

        // 通过person对象就能够拿到一系列的信息
        // GameStatus对象也是一种信息的载体，记录的是游戏相关的信息 -> 封装思想

        // 拿到游戏信息就可以操纵游戏

    }
}
