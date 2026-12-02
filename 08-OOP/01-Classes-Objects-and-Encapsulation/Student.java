import java.util.Scanner;

/** Demonstrates a class, constructor, object and encapsulated fields. */
public class Student {
    private final String name;
    private final int roll;

    public Student(String name, int roll) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be blank.");
        }
        if (roll <= 0) {
            throw new IllegalArgumentException("Roll number must be positive.");
        }

        this.name = name; // this.name refers to the field belonging to this object.
        this.roll = roll;
    }

    // Getters provide access without making the fields public.
    public String getName() {
        return name;
    }

    public int getRoll() {
        return roll;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Student name: ");
        String name = sc.nextLine();

        System.out.print("Roll number: ");
        int roll = sc.nextInt();

        if (name.isBlank() || roll <= 0) {
            System.out.println("Name must not be blank and roll number must be positive.");
            sc.close();
            return;
        }

        Student student = new Student(name, roll);
        System.out.println("Name: " + student.getName());
        System.out.println("Roll: " + student.getRoll());
        sc.close();
    }
}
