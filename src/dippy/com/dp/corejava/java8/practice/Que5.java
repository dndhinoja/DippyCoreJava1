package dippy.com.dp.corejava.java8.practice;

import java.util.List;

public class Que5 {
    public static void main(String[] args) {
        List<Integer> list = List.of(1,1,2,1,21,1,21,3);
        int totalEle = (int) list.stream()
                .count();
        System.out.println(totalEle);
    }
}
