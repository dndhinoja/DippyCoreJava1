package dippy.com.dp.corejava.java8.practice;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Que9 {
    public static void main(String[] args) {
        List<Integer> list = List.of(1,1,2,1,21,1,21,3);
        List<Integer> list1 = list.stream()
                .sorted(Comparator.comparing(i -> i.intValue()))
                .collect(Collectors.toList());
        System.out.println(list1);

        list.stream()
                .sorted(Collections.reverseOrder(Comparator.comparing(i -> i.intValue())))
                .collect(Collectors.toList());
    }
}
