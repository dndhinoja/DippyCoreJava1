package dippy.com.dp.corejava.java8.practice;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Que7 {

    public static void main(String[] args) {
        String input = "Java Hungry Blog Alive is Awesome";
        Set<Character> set = new HashSet<>();
        Optional<Character> c = input.chars()
                .mapToObj(i -> Character.toLowerCase(Character.valueOf((char)i)))
                .filter(i -> !set.add(i))
                .findFirst();
        System.out.println(c);

        Optional<Character> c1 =
                input.chars()
                .mapToObj(i -> Character.toLowerCase(Character.valueOf((char)i)))
                        .collect(Collectors.groupingBy(Function.identity(),
                                LinkedHashMap::new, Collectors.counting()))
                        .entrySet()
                        .stream()
                        .filter(i -> i.getValue()==1)
                        .map(i -> i.getKey())
                        .findFirst();
        System.out.println(c1);

    }
}
