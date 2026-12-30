package dippy.com.dp.corejava.java8;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CollectorsMethods {
    public static void main(String[] args) {
        InstructorOperation instructorOperation = new InstructorOperation();
        Map<String, Long> map = instructorOperation.getAllInstructor().stream()
                .collect(Collectors.groupingBy(instructor -> instructor.getName(), Collectors.counting()));
        System.out.println(map.entrySet());

        Map<String, List<String>> listMap = instructorOperation.getAllInstructor()
                                    .stream()
                                    .collect(Collectors.groupingBy(a -> a.getName(),
                                            Collectors.flatMapping(b -> b.getCourses().stream(), Collectors.toList())));
        System.out.println(listMap.entrySet());

        Map<Boolean, List<String>> listMap1 = instructorOperation.getAllInstructor()
                .stream()
                .collect(Collectors.groupingBy(a -> a.getName().equals("ABC"),
                        Collectors.flatMapping(b -> b.getCourses().stream(), Collectors.toList())));
        System.out.println(listMap1.entrySet());
    }
}
