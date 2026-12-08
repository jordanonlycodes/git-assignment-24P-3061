
public class GradeTracker {

    public static void main(String[] args) {

        // Create first student
        Student student1 = new Student(
            "Ali",
            "24P-001",
            new double[]{85, 90, 80}
        );

        // Create second student
        Student student2 = new Student(
            "Ahmed",
            "24P-002",
            new double[]{70, 75, 80}
        );

        // Create third student
        Student student3 = new Student(
            "Sara",
            "24P-003",
            new double[]{95, 92, 98}
        );

        // Print student averages
        System.out.println(student1.getName() + " Average: " + student1.average());

        System.out.println(student2.getName() + " Average: " + student2.average());

        System.out.println(student3.getName() + " Average: " + student3.average());
    }
}
