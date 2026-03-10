package test.reflect;

/**
 * 匿名内部类
 */
public class AnonymousInnerApplication {
    public static void main(String[] args) {
        // Pig
        // 1. 可以创建Animal接口的实现类
        // 2. Pig用的次数比较少，我们不想单独创建一个类，可以直接使用匿名内部类
        // 直接去new接口
        // 匿名内部类的断点要执行到对应的对象的方法的时候才会进入
        Animal animal = new Animal() {
            @Override
            public void eat() {
                System.out.println("吃猪粮");
            }
        };
        animal.eat();
    }
}
