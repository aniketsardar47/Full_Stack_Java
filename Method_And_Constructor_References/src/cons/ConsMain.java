package cons;

public class ConsMain {
    public static void main(String[] args) {
        System.out.println("Learning Constructor reference");

        //Old Method
//        Provider provider = () -> {
//            return new Student();
//        };

        //New Method for Constructor Reference
        Provider provider = Student::new;

        Student student = provider.getStudent();
        student.display();
    }
}
