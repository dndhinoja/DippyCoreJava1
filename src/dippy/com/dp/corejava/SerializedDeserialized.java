package dippy.com.dp.corejava;

import java.io.*;

public class SerializedDeserialized {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        FileOutputStream fileOutputStream = new FileOutputStream("bcd.txt");
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
        objectOutputStream.writeObject(new Student(1));
        objectOutputStream.close();
        fileOutputStream.close();

        FileInputStream fileInputStream = new FileInputStream("bcd.txt");
        ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
        Student s2  = (Student) objectInputStream.readObject();
        System.out.println(s2);
    }
}
class Student implements Serializable{
    int rollNo;

    public Student(int rollNo) {
        this.rollNo = rollNo;
    }

    @Override
    public String toString() {
        return "Student{" +
                "rollNo=" + rollNo +
                '}';
    }
}
