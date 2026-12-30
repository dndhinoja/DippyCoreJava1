package dippy.com.dp.corejava;

public class ExceptionHandling {
    public static void main(String[] args) {
        int a = 5, b=5;
        try {
        System.out.println(a/b);
        System.out.println("Hi");
        throw new MyException();
        }
        catch (ArithmeticException e){
            System.out.println(e.getMessage());
        }
        catch (MyException m){
            m.getMesssage();
        }
    }
}
class MyException extends Exception{
    public void getMesssage(){
        System.out.println("MyException");
    }
}
