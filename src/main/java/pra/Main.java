package pra;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

//        int []arr = {1,2,3,4,5};
//        int sum = Arrays.stream(arr).sum(); // 快速求和
//
//        //Arrays.setAll(arr, i -> i * 2); // nums 变为 [0, 2, 4, 6]\
//        System.out.println("Arr:"+Arrays.toString(arr)+", Sum:"+sum);
//
//        List<String> list = new ArrayList<>();
//
//        list.add("Hello");
//        list.add("World");
//        System.out.println(list.get(0));

        int[] arr1 = {3, 1, 4, 1, 5};
        Arrays.sort(arr1);

        int[] dp = new int[10];
        Arrays.fill(dp, -1);
        // System.out.println("DP:"+Arrays.toString(dp));

        //3.将数组转换为集合
        List<Integer> list = new ArrayList<>();
        for (int num : arr1) {
            list.add(num);
        }
//        for (int i = 0; i < arr1.length; i++) {
//            list.add(arr1[i]);
//        }

        System.out.println("List:" + list);
    }
}
