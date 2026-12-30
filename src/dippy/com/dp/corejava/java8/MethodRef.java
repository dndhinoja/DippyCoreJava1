package dippy.com.dp.corejava.java8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MethodRef {
    static int l = 0;
    public static void main(String[] args) {
        List<Person> list = new ArrayList<>();
        list.add(new Person(1, "Dipali"));
        list.add(new Person(2, "Nirav"));

        List<String> list1 = new ArrayList<>();
        list1.add("Dipali");
        list1.add("Nirav");

        List<Integer> list2 = List.of(1, 2,3);

        Collections.sort(list, Person::compare);
        Collections.sort(list1, String::compareToIgnoreCase);
        Collections.sort(list1, (str1, str2) -> str1.compareToIgnoreCase(str2));
        Collections.sort(list, (p1, p2) -> p1.compare(p2));
        //Collections.sort(list, (p1, p2) -> p1.compare(p1, p2));
        Collections.sort(list, Person::compare);

        list2.forEach(i -> System.out.println(i.intValue()));
        list2.forEach(Person::sayHi);

        int i =0;

        list2.forEach(j -> System.out.println("Hi"+l++));
    }
}
class Person{
    int age;
    String name;

    public Person(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int compare(Person o1){
        return o1.getAge();
    }
    public static void sayHi(Integer i){
        System.out.println("Hi");
    }
}
