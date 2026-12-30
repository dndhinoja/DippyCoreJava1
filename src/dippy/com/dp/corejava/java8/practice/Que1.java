package dippy.com.dp.corejava.java8.practice;

import java.util.List;
import java.util.stream.Collectors;

public class Que1 {
    public static void main(String[] args) {
        List<Integer> list = List.of(1, 2,3,4,5);
        List<Integer> evenNumbers = list.stream()
                .filter(i -> i%2==0)
                .collect(Collectors.toList());
        System.out.println(evenNumbers);
    }
}
