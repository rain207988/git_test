package pra;
import java.util.*;
public class HashMapExample {
    public static void main(String[] args) {
        Map<Character, Integer> map = new HashMap<>();
//
        String key1 = "pratice";
        //统计字符串中每个字符出现的次数
        for (char c : key1.toCharArray()) {
            map.put(c,map.getOrDefault(c,0)+1);
        }
        System.out.println("HashMap: " + map);
    }
}

