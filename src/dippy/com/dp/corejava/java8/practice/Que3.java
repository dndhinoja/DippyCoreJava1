package dippy.com.dp.corejava.java8.practice;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Que3 {
    public static void main(String[] args) {
        List<Integer> list = List.of(1,1,2,1,21,1,21,3);
        List<Integer> list1 = list.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .filter(i -> i.getValue()>1)
                .map(j -> j.getKey())
                .collect(Collectors.toList());
        System.out.println(list1);

        Integer i = list.stream()
                .findFirst()
                .get();
        System.out.println(i);
    }
}
