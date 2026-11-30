interface Message {
    void display();
}

public class LambdaDemo {

    public static void main(String[] args) {

        Message m = () -> System.out.println("Hello Students");

        m.display();
    }
}