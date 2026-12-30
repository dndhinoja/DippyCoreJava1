package dippy.com.dp.corejava.java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamIntermediateOperation {
    public static void main(String[] args) {
        InstructorOperation instructorOperation = new InstructorOperation();
        List<Instructor> list = instructorOperation.getAllInstructor();

        List<List<String>> courses = list.stream()
                .map((Instructor instructor) -> {return instructor.getCourses();})
                .collect(Collectors.toList());
        courses.forEach(courses1 -> System.out.println(courses1));

        List<String> coursesDistinct = list.stream()
                .map(instructor -> instructor.getCourses())
                .flatMap(l -> l.stream())
                .distinct()
                .collect(Collectors.toList());
        coursesDistinct.forEach(courses1 -> System.out.println(courses1));
    }
}

class InstructorOperation{
    public List<Instructor> getAllInstructor(){
        Instructor instructor = new Instructor("Dipali", Arrays.asList("Math", "Physics"));
        Instructor instructor1 = new Instructor("Nirav", Arrays.asList("Math", "Chemical"));
        Instructor instructor2 = new Instructor("Dipali", Arrays.asList("Math", "Physics"));
        return Arrays.asList(instructor, instructor1, instructor2);
    }
}

class Instructor{
    String name;
    List<String> courses;

    public Instructor(String name, List<String> courses) {
        this.name = name;
        this.courses = courses;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getCourses() {
        return courses;
    }

    public void setCourses(List<String> courses) {
        this.courses = courses;
    }

    public static void getDetails(){
        System.out.println("Hi Hello");
    }
}
