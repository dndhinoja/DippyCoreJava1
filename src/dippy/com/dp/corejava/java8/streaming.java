package dippy.com.dp.corejava.java8;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class streaming {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("ABC", "Dipali");
        list.forEach(l -> System.out.println(l));
        Predicate<String> predicate1 = i -> i.equals("Dipali");
        list.forEach(l -> {
            if(predicate1.test(l))
                System.out.println(l);;
        });
        list.stream().map(s -> s.equals("Dipali")).collect(Collectors.toList());

        Predicate<Integer> predicate = new Predicate<Integer>() {
            @Override
            public boolean test(Integer integer) {
                System.out.println("Hi");
                return false;
            }
        };
        System.out.println(predicate.test(10));

        Predicate<Integer> predicate2 = i -> {
            System.out.println("HI");return i>10;};

        Function<Integer, List<String>> f = i -> Arrays.asList("args");
        Function<List<String>, String> f1= i -> "Hello";
        Function<Integer, String> f2 = f.andThen(f1);
        System.out.println(f2.apply(1));
    }
}
