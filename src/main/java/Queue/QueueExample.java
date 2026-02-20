package Queue;

import java.util.LinkedList;
import java.util.*;

public class QueueExample {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>();
        Queue<String> queue1 = new ArrayDeque<>();
        queue1.offer("First");
        queue1.offer("Second");
        /**
        当你在 Java 中使用 System.out.println() 或字符串连接（+ 操作符）来打印一个对象时，
        Java 会自动调用该对象的 toString() 方法。
         */
        System.out.println("Queue:" + queue1);

        System.out.println("Queue:" + queue);
    }
}
