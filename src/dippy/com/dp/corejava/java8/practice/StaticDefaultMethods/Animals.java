package dippy.com.dp.corejava.java8.practice.StaticDefaultMethods;

public interface Animals {
    public default void walk(){
        System.out.println("Animals can walk");
    }
}

