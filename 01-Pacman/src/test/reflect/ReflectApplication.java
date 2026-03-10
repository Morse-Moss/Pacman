package test.reflect;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

/**
 * 反射技术的主要应用场景：
 * 1. 框架技术 --> 进一步深入学习Java，深入各种框架的底层，你会经常看到反射技术的身影
 * 2. 配置文件
 * 3. 数据库连接
 */
public class ReflectApplication {
    public static void main(String[] args) throws ClassNotFoundException, InstantiationException, IllegalAccessException, IOException {
        //Animal animal = new Chicken(); // 想要把动物写到配置文件里
        // 小动物写在parameter.properties文件里
        // 下面的animal的实例根据配置文件中的值来创建

        // 之前创建实例的方式 new 类名()
        // 使用反射技术，也是可以创建实例的
        // 反射技术：通过类的全限定类名，来创建实例
        // 类名从配置文件中来获取可以不？我们前面做过把值写在配置文件里 -> jdbc
        String animalName = getAnimalNameFromProperties();
        Class<?> clazz = Class.forName("test.reflect." + animalName);
        // newInstance() 是一个方法，用来创建实例(对象)
        // 这里的clazz是dog类的Class对象，创建的就是dog类的实例；如果是chicken的class对象，创建的就是chicken类的实例
        Animal animal = (Animal) clazz.newInstance();
        animal.eat();
    }

    private static String getAnimalNameFromProperties() throws IOException {
        // 这段代码在JDBC阶段我们写过，可以回顾一下(加载配置文件中的值)
        // 机试过程中有可能会写的代码，从配置文件中获取值 -> 更加灵活
        Properties properties = new Properties();
        // 配置文件加载路径 -> 这里写的是相对路径
        // 放在01-Pacman下面，这个是module的根路径 -> main方法默认的加载路径就是module的根路径
        properties.load(new FileInputStream("parameter.properties"));
        String animalName = properties.getProperty("animal");
        return animalName;
    }
}
