import java.io.*;

class Student implements Serializable {

    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
}

public class SerializationDemo {

    public static void main(String[] args) {

        try {
            Student s = new Student(101, "Arun", 90);

            FileOutputStream fos =
                    new FileOutputStream("student.txt");

            ObjectOutputStream oos =
                    new ObjectOutputStream(fos);

            oos.writeObject(s);

            oos.close();
            fos.close();

            System.out.println("Object saved successfully");

        } catch (IOException e) {
            System.out.println(e);
        }
    }
}