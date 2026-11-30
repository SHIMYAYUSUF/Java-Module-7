import java.io.*;

public class DeserializationDemo {

    public static void main(String[] args) {

        try {
            FileInputStream fis =
                    new FileInputStream("student.txt");

            ObjectInputStream ois =
                    new ObjectInputStream(fis);

            Student s = (Student) ois.readObject();

            System.out.println("Student ID: " + s.id);
            System.out.println("Student Name: " + s.name);
            System.out.println("Student Marks: " + s.marks);

            ois.close();
            fis.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}