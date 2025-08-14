package MIE_Java;
import java.util.ArrayList;
import java.util.Scanner;

public class Student {
    private String name;
    private int age;
    private String studentId;
    private double grade;
    private ArrayList<String> students;

    public Student() {
        students = new ArrayList<>();
    }

    public Student(String name, int age, String studentId, double grade) {
        students = new ArrayList<>();
        this.name = name;
        this.age = age;
        this.studentId = studentId;
        this.grade = grade;
    }

    protected void addNewStudent() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        System.out.print("Enter student age: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter student ID: ");
        String studentId = scanner.nextLine();
        System.out.print("Enter student grade: ");
        // converting the input to double
        double grade = Double.parseDouble(String.valueOf(scanner.nextDouble()));
        // adding the student to the array list
        students.add(name + ", " + age + ", " + studentId + ", " + grade);
        System.out.println("Student added: " + name + ", " + age + ", " + studentId + ", " + grade);
    }

    protected void editStudent() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter student ID to edit: ");
        // converting input to lowercase for case-insensitive search
        String studentId = scanner.nextLine();
        // editing student details from the array list
        for (int i = 0; i < students.size(); i++) {
            String student = (String) students.get(i);
            if (student.contains(studentId)) {
                System.out.println("Editing student: " + student);
                System.out.print("Enter new name: ");
                String newName = scanner.nextLine();
                System.out.print("Enter new age: ");
                int newAge = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Enter new student ID: ");
                String newStudentId = scanner.nextLine();
                System.out.print("Enter new grade: ");
                double newGrade = scanner.nextDouble();
                students.set(i, newName + ", " + newAge + ", " + newStudentId + ", " + newGrade);
                System.out.println("Student updated: " + newName + ", " + newAge + ", " + newStudentId + ", " + newGrade + "%");
            } else {
                System.out.println("Student with ID " + studentId + " not found.");
            }
        }
    }
    // method to remove student from array list
    protected void deleteStudent() {
        try {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Deleting student with ID: " + studentId);
    System.out.print("Enter student ID to delete: ");
    String studentId = scanner.nextLine();

            boolean removed = false;
            for(int j = 0; j < students.size(); j++){
                String student = students.get(j);
                if (student.contains(studentId)) {
                    System.out.println("Removing student: " + student);
                    students.remove(j);
                    removed = true;
                    break;
                }

            }
            if(!removed){
                throw new Exception("Student not found: " + studentId);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }


    }
    // method to display all students in the array list
    protected void displayStudents(){
        if (students.isEmpty()) {
            System.out.println("No students in the list.");
        } else {
            System.out.println("Students:");
            for (Object student : students) {
                System.out.println(student);
            }
        }
    }
    // method to calculate the average grade of all students
    protected double calculateAvg(){
        double total = 0;
        int count = 0;
        for (String student : students) {
            String[] details = student.split(", ");
            if (details.length > 3) {
                try {
                    double grade = Double.parseDouble(details[3]);
                    total += grade;
                    count++;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid grade format for student: " + student);
                }
            }
        }
        return count > 0 ? total / count : 0;
    }
}
