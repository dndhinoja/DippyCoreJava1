package dippy.com.dp.corejava.java8;

import java.util.stream.Collectors;

public class MethodRefrence {
    public static void main(String[] args) {
        InstructorOperation instructorOperation = new InstructorOperation();
        instructorOperation.getAllInstructor()
                .stream()
                .map(Instructor::getCourses)
                .collect(Collectors.toList());


        instructorOperation.getAllInstructor()
                .stream()
                .map(i -> i.getCourses())
                .collect(Collectors.toList());

//        instructorOperation.getAllInstructor()
//                .stream()
//                .map(Instructor::getDetails)
//                .collect()

    }
}
