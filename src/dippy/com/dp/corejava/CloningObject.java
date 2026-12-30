package dippy.com.dp.corejava;

//Shallow Clone
//public Object clone() throws CloneNotSupportedException {
//return super.clone();}


//Deep Clone

//Deep Clone is a process in which we create a copy of an object along with the objects to which it refers.
// In other words, a deep clone creates a new instance of the object and also creates new instances of all the objects that are referenced by the original object.
// This means that changes made to the cloned object do not affect the original object and vice versa.

//public Object clone() throws CloneNotSupportedException {
//TestDeepClone testDeepClone = (TestDeepClone) super.clone();
//testDeepClone.internalTestClone = new InternalTestClone();
//testDeepClone.internalTestClone.x = internalTestClone.x;
//testDeepClone.internalTestClone.y = internalTestClone.y;
//return testDeepClone;}

public class CloningObject {
    public static void main(String[] args) throws CloneNotSupportedException {
        TestClone testClone = new TestClone();
        testClone.a = 10;
        testClone.b = 11;
        testClone.internalTestClone.x = 12;

        TestClone testClone1 = (TestClone) testClone.clone();
        testClone1.internalTestClone.x = 111;

        System.out.println(testClone.a + "" +testClone.b + " :A & B & X " + testClone.internalTestClone.x);
        System.out.println(testClone1.a + " " +testClone1.b + " :A & B & X "+ testClone1.internalTestClone.x);

        System.out.println("-----------");

        TestDeepClone testDeepClone = new TestDeepClone();
        testDeepClone.a = 10;
        testDeepClone.b = 11;
        testDeepClone.internalTestClone.x = 12;

        TestDeepClone testDeepClone1 = (TestDeepClone) testDeepClone.clone();
        testDeepClone1.internalTestClone.x = 111;

        System.out.println(testDeepClone.a + "" +testDeepClone.b + " :A & B & X " + testDeepClone.internalTestClone.x);
        System.out.println(testDeepClone1.a + " " +testDeepClone1.b + " :A & B & X "+ testDeepClone1.internalTestClone.x);
    }
}
class TestClone implements Cloneable{
    int a,b;
    InternalTestClone internalTestClone = new InternalTestClone();

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
class TestDeepClone implements Cloneable{
    int a,b;
    InternalTestClone internalTestClone = new InternalTestClone();

    public Object clone() throws CloneNotSupportedException {
        TestDeepClone testDeepClone = (TestDeepClone) super.clone();
        testDeepClone.internalTestClone = new InternalTestClone();
        testDeepClone.internalTestClone.x = internalTestClone.x;
        testDeepClone.internalTestClone.y = internalTestClone.y;
        return testDeepClone;
    }
}
class InternalTestClone{
    int x, y;
}