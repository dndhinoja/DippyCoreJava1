package dippy.com.dp.corejava.java8.practice;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Que2 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(11); list.add(21);list.add(15);
        List<Integer> list1 = list.stream()
                .map(i -> i.toString())
                .filter(i -> i.startsWith("1"))
                        .map(i -> Integer.valueOf(i))
                                .collect(Collectors.toList());
        System.out.println(list1);
    }
}
