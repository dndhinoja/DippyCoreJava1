package dippy.com.dp.corejava.java8.practice.StaticDefaultMethods;

public interface Birds {

    public default void walk(){
        System.out.println("Birds can walk also");
    }
}
