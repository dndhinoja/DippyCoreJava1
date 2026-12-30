package dippy.com.dp.corejava.java8;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class BoxingUnboxing {
    public static void main(String[] args) {
        IntStream intStream = IntStream.of(1,2,3,4,5);
        intStream.boxed().collect(Collectors.toList()); // Collection can do boxing and unboxing by itself, but not stream

        IntStream intStream1 = IntStream.of(1,2,3,4,5);
        List<String> list = intStream1.mapToObj(i -> Integer.toBinaryString(i))
                .collect(Collectors.toList());
        System.out.println(list);
    }
}
