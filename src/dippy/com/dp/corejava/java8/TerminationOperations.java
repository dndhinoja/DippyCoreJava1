package dippy.com.dp.corejava.java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.BinaryOperator;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TerminationOperations {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4);
        Comparator<Integer> comparator = (a,b) -> a.compareTo(b);
        Comparator<Integer> comparator1 = Comparator.comparing((Integer i) -> i.intValue());
        Optional<Integer> i = list.stream().reduce(BinaryOperator.maxBy((a,b) -> a.compareTo(b)));
        Optional<Integer> i1 = list.stream().reduce(BinaryOperator.maxBy(comparator1));
        //Max(Comparator)
        //Min(Comparator)
        //reduce(BinaryOperator) -> for max operation reduce(BinaryOperator.maxBy(Comparator))

        Stream s = Stream.iterate(0, j -> ++j).limit(10);
        System.out.println(s.collect(Collectors.toList()));

        System.out.println(Stream.generate(()-> 1).limit(5).collect(Collectors.toList()));

    }
}
