import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true){
            System.out.println("Choose an option");
            System.out.println("1. Add Students");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Update Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = input.nextInt();

            switch (choice){
                case 1:
                    System.out.print("Enter student ID: ");
                    int id = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter student name: ");
                    String name = input.nextLine();

                    System.out.print("Enter student age: ");
                    int age = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter course: ");
                    String course = input.nextLine();

                    FileHandler fileHandler =  new FileHandler();

                    if (fileHandler.studentExists(id)){
                        System.out.println("Student ID already exists!");
                    }else {
                        Student student = new Student(id, name, age, course);
                        fileHandler.saveStudent(student);
                    }
                    break;

                case 2:
                    FileHandler filehandler= new FileHandler();
                    filehandler.viewStudents();
                    break;
                case 3:
                    System.out.print("Enter student Id: ");
                    int studentId = input.nextInt();
                    FileHandler fileHandler2 = new FileHandler();
                    fileHandler2.searchStudent(studentId);
                    break;

                case 4:
                    System.out.print("Enter student Id to delete: ");
                    int deleteId = input.nextInt();
                    FileHandler fileHandler3 = new FileHandler();
                    fileHandler3.deleteStudent(deleteId);

                case 5:
                    System.out.print("Enter student ID to update: ");
                    int updateId = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter student name to update: ");
                    String updateName = input.nextLine();

                    System.out.print("Enter student age to update: ");
                    int updateAge= input.nextInt();
                    input.nextLine();

                    System.out.print("Enter student course to update: ");
                    String updateCourse = input.nextLine();

                    FileHandler updateFunc = new FileHandler();
                    updateFunc.updateStudent(updateId, updateName, updateAge, updateCourse);
                    break;

                case 6:
                    return;
                default:
                    System.out.println("Invalid input");
            }
        }
    }
}