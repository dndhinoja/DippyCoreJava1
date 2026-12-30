package dippy.com.dp.corejava.java8.practice;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Que6 {
    public static void main(String[] args) {
        List<Integer> list = List.of(1,1,2,1,21,1,21,3);
        Optional<Integer> integer = list.stream()
                .max(Comparator.comparing(i -> i.intValue()));
        System.out.println(integer);
    }
}
