package dippy.com.dp.corejava;

public class StringExample {
    public static void main(String[] args) {
        String s1 = "Dippy";
        String s2 = new String("Dippy");
        String s3 = s2.intern();

        System.out.println(s1.equals(s2));
        System.out.println(s2.equals(s3));
        System.out.println(s3.equals(s1));

        System.out.println(s1==s2);
        System.out.println(s2==s3);
        System.out.println(s3==s1);
    }
}
class StringBuilderExample{
    public static void main(String[] args) {
        StringBuilder stringBuilder = new StringBuilder("ABC");
        stringBuilder.append("D");
        System.out.println(stringBuilder);
        //Synchronize (while operation lock string for modifying)
        StringBuffer stringBuffer = new StringBuffer("ZYX");
        stringBuffer.append("W");
        System.out.println(stringBuffer);
    }
}
