package dippy.com.dp.corejava.java8.practice.StaticDefaultMethods;

public class Zoo implements Animals, Birds{

    public static void main(String[] args) {
        Zoo zoo = new Zoo();
        zoo.walk();
    }

    @Override
    public void walk() {
        Birds.super.walk();
    }
}
