package tejal;


import java.util.*;

class Student {
    String id;
    String name;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name;
    }
}

class StudentComparator implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        return s1.getName().compareTo(s2.getName());
    }
}

public class task9 {
    private ArrayList<Student> studentList;
    private HashMap<String, Student> studentMap;

    public task9() {
        this.studentList = new ArrayList<>();
        this.studentMap = new HashMap<>();
    }

    public void addStudent(Student student) {
        studentList.add(student);
        studentMap.put(student.getId(), student);
    }

    public void displayAllStudents() {
        for (Student student : studentList) {
            System.out.println(student);
        }
    }

    public void sortStudents() {
        Collections.sort(studentList, new StudentComparator());
    }

    public void removeDuplicates() {
        Set<Student> studentSet = new HashSet<>(studentList);
        studentList.clear();
        studentList.addAll(studentSet);
    }

    public void fastLookup(String id) {
        Student student = studentMap.get(id);
        if (student != null) {
            System.out.println("Found: " + student);
        } else {
            System.out.println("Student not found!");
        }
    }

    public void printReport() {
        System.out.println("--- Student Report ---");
        displayAllStudents();
    }

    public static void main(String[] args) {
        task9 sms = new task9();

        // Adding students
        sms.addStudent(new Student("1", "vera"));
        sms.addStudent(new Student("2", "sita"));
        sms.addStudent(new Student("3", "ram"));
        sms.addStudent(new Student("1", "sai")); // Duplicate

        // Remove duplicates
        sms.removeDuplicates();

        // Display all students
        System.out.println("All Students:");
        sms.displayAllStudents();

        // Sort students by name
        sms.sortStudents();
        System.out.println("\nSorted Students:");
        sms.displayAllStudents();

        // Fast lookup
        sms.fastLookup("2");

        // Print report
        sms.printReport();
    }
}