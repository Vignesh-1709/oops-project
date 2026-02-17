import java.util.*;

public class StudentService {

    private List<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
        System.out.println("Student added successfully!");
    }

    public void removeStudent(int id) {
        students.removeIf(s -> s.getId() == id);
        System.out.println("Student removed!");
    }

    public Student searchStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) return s;
        }
        return null;
    }

    public void updateStudent(int id, String newName, int newAge) {
        for (Student s : students) {
            if (s.getId() == id) {
                students.remove(s);
                students.add(new Student(id, newName, newAge));
                System.out.println("Student updated!");
                return;
            }
        }
        System.out.println("Student not found!");
    }

    public void displayAll() {
        if (students.isEmpty()) System.out.println("No students found");

        for (Student s : students) {
            System.out.println(s);
        }
    }

    public void sortByName() {
        students.sort(Comparator.comparing(Student::getName));
        System.out.println("Sorted by name!");
    }
}
