package dippy.com.dp.corejava.java8;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Problems {
    public static void main(String[] args) {
        String str = "Java is Best";

        Character c = str.chars()
                .mapToObj(i -> Character.toLowerCase(Character.valueOf((char) i)))
                .collect(Collectors.groupingBy(Function.identity(),
                        () -> new LinkedHashMap<>(),
                        Collectors.counting()))
                .entrySet()
                .stream()
                .filter(characterLongEntry -> characterLongEntry.getValue()==1L)
                .map(j -> j.getKey())
                .findFirst()
                .get();
        System.out.println(c);

        List<Test> listOfTest =  str.chars()
                .mapToObj(i -> new Test(i))
                    .collect(Collectors.toList());

        //List<Integer> -> List<String>
        List<Integer> list = List.of(1, 2, 3, 4);

        List<String> l = list.stream()
                .mapToInt(i -> i.intValue())
                .mapToObj(j -> Integer.toBinaryString(j))
                .collect(Collectors.toList());
        System.out.println(l);

        //List<String> -> List<Integer>
        List<String> list1 = List.of("1", "2", "3");
        List<Integer> l1 = list1.stream()
                .mapToInt(i -> Integer.valueOf(i))
                .mapToObj(j -> new Integer(j))
                .collect(Collectors.toList());
        System.out.println(l1);

        List<String> l11 = list.stream()
                .map(i -> i.toString())
                .collect(Collectors.toList());
        System.out.println(l11);

        List<Integer> l111 = list1.stream()
                .map(i -> Integer.valueOf(i))
                .collect(Collectors.toList());
    }
}
class Test{
    int i;

    public Test(int i) {
        this.i = i;
    }
}
