package MIE_Java;

public class Main extends Student{
    public static void main(String[] args) {
        Student student = new Student();
        student.addNewStudent();
        student.displayStudents();
        student.addNewStudent();
        student.displayStudents();
        student.editStudent();
        student.addNewStudent();
        student.calculateAvg();
        System.out.println("The average grade is: " + student.calculateAvg());

    }
}
