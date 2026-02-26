public class Student extends Person {
    private String studentId;

    public Student() {
        super();
    }

    public Student(String firstName, String lastName, String gender, String studentId) {
        super(firstName, lastName, gender);
        this.studentId = studentId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    @Override
    public String toString() {
        return super.toString() +
               ", Student studentId=" + studentId;
    }

    public boolean equals(Student s) {
        if (s == null) {
            return false;
        }

        return super.equals(s) &&
               studentId.equals(s.studentId);
    }
}

class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Alice", "Brown", "Female", "S123");
        Student s2 = new Student("Alice", "Brown", "Female", "S123");

        System.out.println(s1);

        if (s1.equals(s2)) {
            System.out.println("Students are equal.");
        } else {
            System.out.println("Students are NOT equal.");
        }
    }
}