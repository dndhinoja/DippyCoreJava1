package dippy.com.dp.corejava.ComparableAndComparator;

public class SingletonPattern {
    private SingletonPattern(){}
    public static SingletonPattern instance;
    public static SingletonPattern getInstance(){
        synchronized (SingletonPattern.class) {
            if (instance == null)
                instance = new SingletonPattern();
        }
        return instance;
    }
}
