import java.util.Arrays;

public class Teacher extends Person {

    private String department;
    private String[] courses;

    public Teacher() {
        super();
    }

    public Teacher(String firstName, String lastName, String gender,
                   String department, String[] courses) {
        super(firstName, lastName, gender);
        this.department = department;
        this.courses = courses;
    }

    public String getDepartment() {
        return department;
    }

    public String[] getCourses() {
        return courses;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setCourses(String[] courses) {
        this.courses = courses;
    }

    @Override
    public String toString() {
        return super.toString() +
               ", Teacher [department=" + department +
               ", courses=" + Arrays.toString(courses) + "]";
    }

    public boolean equals(Teacher t) {
        if (t == null) {
            return false;
        }

        return super.equals(t) &&
               department.equals(t.department) &&
               Arrays.equals(courses, t.courses);
    }

    public class Main {
    public static void main(String[] args) {

        String[] courses1 = {"Math", "Physics"};
        String[] courses2 = {"Math", "Physics"};

        Teacher t1 = new Teacher("John", "Smith", "Male", "Science", courses1);
        Teacher t2 = new Teacher("John", "Smith", "Male", "Science", courses2);

        System.out.println("Teacher 1:");
        System.out.println(t1);

        System.out.println("\nTeacher 2:");
        System.out.println(t2);

        if (t1.equals(t2)) {
            System.out.println("\nTeachers are equal.");
        } else {
            System.out.println("\nTeachers are NOT equal.");
        }
    }
}
}
