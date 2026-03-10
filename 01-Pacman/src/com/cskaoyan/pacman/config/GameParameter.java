package com.cskaoyan.pacman.config;

import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/**
 * 对应：config.properties配置文件
 * 静态成员变量的值 -> 来源于config.properties文件 -> 比如想要看使用的是哪个地图
 *                                                GameParameter.gameMap
 * 想要看行动计划 -> GameParameter.pacmanAgent -> 进一步获得其getPlan()方法的返回值
 * @ClassName GameParameter
 * @Version V1.0
 **/
public class GameParameter {

    // 用来存储键值对信息 -> 来源于config.properties文件
    private static Map<String, String> map ;

    public static String gameMap;
    public static String pacmanAgent;
    public static String ghostAgent;
    public static int timedRedraw;
    public static int ratio;
    public static int foodRatio;
    public static int bgColor;
    public static int wallColor;
    public static int foodColor;
    public static int pacmanColor;
    public static int pacmanEyesColor;
    public static boolean visiblePath;
    public static int pathColor;
    public static int searchedModuleColor;
    public static int depth;


    // 静态代码块 -> 类加载的时候, 就会执行 (JDBC工具类的使用，通过静态代码块加载配置文件中的信息)
    static {
        Properties properties = new Properties();
        try {
            // config.properties加载的时候是相对路径
            // 1. 打开01-Pacman，将config.properties作为这个project的根路径下的配置文件
            // 2. 配置working directory 写到01-Pacman
            // 相对路径是相对于谁的 -> 本质上是相对于working directory
            properties.load(new FileReader("config.properties"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        // 把properties加载的配置上配置的信息:
        //   复制一份到HashMap中
        map = (HashMap<String, String>) new HashMap(properties);

        // 再从map中获取一个个参数, 赋值给全局变量
        // (如果需要类型转化, 转为合适的类型)
        gameMap = map.get("gameMap");
        pacmanAgent = map.get("pacmanAgent");
        ghostAgent = map.get("ghostAgent");
        timedRedraw = Integer.parseInt(map.get("timedRedraw"));
        ratio = Integer.parseInt(map.get("ratio"));
        foodRatio = Integer.parseInt(map.get("foodRatio"));
        bgColor =  Integer.parseInt(map.get("bgColor") , 16);
        wallColor = Integer.parseInt( map.get("wallColor"), 16);
        foodColor = Integer.parseInt(map.get("foodColor"), 16);
        pacmanColor = Integer.parseInt(map.get("pacmanColor"), 16);
        pacmanEyesColor = Integer.parseInt(map.get("pacmanEyesColor"), 16);
        visiblePath =  Boolean.parseBoolean(map.get("visiblePath"));
        pathColor = Integer.parseInt(map.get("pathColor"), 16);
        searchedModuleColor = Integer.parseInt(map.get("searchedModuleColor"), 16);
        depth = Integer.parseInt(map.get("depth"), 16);
    }

}
