public class Student extends Person {

    private String studentId;

    public Student(String name, String email, String studentId) {
        super(name, email);
        this.studentId = studentId;
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Student");
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Student ID: " + studentId);
    }
}
