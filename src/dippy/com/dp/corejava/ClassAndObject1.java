package dippy.com.dp.corejava;


//1.
// Each class are instance of Class class in Java. Class class is used to get the metadata of the class.
// It is present in java.lang package.
// Class class is a final class and it implements Serializable and GenericDeclaration interfaces.
// It has many methods to get the metadata of the class.


//2.
// Object is root class of all classes in java. It is present in java.lang package.
//Object class - methods
//e.g. toString(), equals(), hashCode(), getClass(), wait(), notify(), notifyAll() etc.

//2.2
// equals() method is used to compare the content of two objects.
//It is present in Object class. It is overridden in many classes to compare the content of the objects like String, Integer etc.
//For User Defined classes, we can override equals() method to compare the content of the objects like in below example.

//2.3
// finalized() method is used to perform cleanup operations before the object is garbage collected.
//e.g we can close i/o stream, database connection in that method.
public class ClassAndObject1 {

    public static void main(String[] args) throws ClassNotFoundException {
        Class<?> c = Class.forName("dippy.com.dp.corejava.Toy");
        System.out.println(c);

        Toy t = new Toy();
        Class cc = t.getClass();
        System.out.println(t.getClass());

        Toy toy = new Toy();
        System.out.println(toy.toString());

        toy.a = "Dippy";
        System.out.println("dippy".equals("Dippy"));

        Toy toy2 = new Toy();
        toy2.a = "Dippy";
        System.out.println(toy.equals(toy2));
    }
}
class Toy{
    String a;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Toy toy = (Toy) o;
        return a.equals(toy.a);
    }

//    @Override
//    public int hashCode() {
//        return a.hashCode();
//    }
}
