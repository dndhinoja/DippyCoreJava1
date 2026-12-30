package dippy.com.dp.corejava;

public class ClassAndObject {
    public static void main(String[] args) throws ClassNotFoundException {

        //Every class are type/object of Class class in java.
        Class<?> cl = Class.forName("dippy.com.dp.corejava.Test");
        System.out.println(cl+"TEST");

        //Each class are inheriting from Object class
        //Methods of Object class
        Test test = new Test();
        test.a = "Hi";
        System.out.println(test.toString());

        Test test1 = new Test();
        test1.a = new String("Hi");
        System.out.println(test.equals(test1));
    }
}

class Test{
    String a;
    public void print(){
        System.out.println("Print method");
    }

    @Override
    public String toString() {
        return "Test{" +
                "a='" + a + '\'' +
                '}';
    }

//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (o == null || getClass() != o.getClass()) return false;
//
//        Test test = (Test) o;
//
//        return a != null ? a.equals(test.a) : test.a == null;
//    }
//
//    @Override
//    public int hashCode() {
//        return a != null ? a.hashCode() : 0;
//    }
}
