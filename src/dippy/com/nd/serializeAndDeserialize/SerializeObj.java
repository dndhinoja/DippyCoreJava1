package dippy.com.nd.serializeAndDeserialize;

import java.io.*;

public class SerializeObj {

    public static void main(String[] args) throws IOException {

        try {
            Student student = new Student(1,"Dipai");
            FileOutputStream fileOutputStream = new FileOutputStream("/Users/dipalidhinoja/Downloads/abc.txt");
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(student);
            objectOutputStream.close();
            objectOutputStream.flush();
            System.out.println("Serialize done");

            FileInputStream fileInputStream = new FileInputStream("/Users/dipalidhinoja/Downloads/abc.txt");
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
            Student student1 = (Student) objectInputStream.readObject();
            System.out.println("Student ID: "+student1.id+" Student Name: "+student1.name);
            objectInputStream.close();
        }
        catch (Exception e){
            System.out.println("hi"+e.getMessage());
        }
    }
}
