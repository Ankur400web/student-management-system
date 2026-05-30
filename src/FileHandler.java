import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.File;

public class FileHandler {
    public void saveStudent(Student student){
        try{
            FileWriter fw = new FileWriter("students.txt", true);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write(student.toString());
            bw.newLine();
            bw.close();
            System.out.println("Student saved successfully");
        }catch (IOException e){
            System.out.println("Error while saving student");
        }
    }
    public void viewStudents(){
        try{
            FileReader fr = new FileReader("students.txt");
            BufferedReader br = new BufferedReader(fr);
            String line;
            while ((line= br.readLine())!=null){
                String[] parts = line.split(",");

                System.out.println("------------------------");
                System.out.println("ID     : " + parts[0]);
                System.out.println("Name   : " + parts[1]);
                System.out.println("Age    : " + parts[2]);
                System.out.println("Course : " + parts[3]);
                System.out.println("------------------------");
            }
            br.close();
        }catch (IOException e){
            System.out.println("Error while reading student records.");
        }
    }
    public void searchStudent(int searchId){
        boolean found = false;
        try {
            FileReader fr = new FileReader("students.txt");
            BufferedReader br = new BufferedReader(fr);
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                if (id == searchId) {
                    System.out.println("Student Found: ");
                    System.out.println("ID: " + parts[0]);
                    System.out.println("Name: " + parts[1]);
                    System.out.println("Age: " + parts[2]);
                    System.out.println("Course: " + parts[3]);
                    found = true;
                    break;
                }
            }
            br.close();
            if (!found) {
                System.out.println("Student not found");
            }
        }catch(IOException e){
            System.out.println("Error while searching student");
        }
    }
    public void deleteStudent(int deleteId){
        boolean found = false;

        try {
            File inputfile = new File("students.txt");
            File tempfile = new File("temp.txt");

            BufferedReader br = new BufferedReader(new FileReader(inputfile));
            BufferedWriter bw = new BufferedWriter(new FileWriter(tempfile));

            String line;

            while ((line= br.readLine())!=null){
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                if (id!=deleteId){
                    System.out.println(line);
                    bw.write(line);
                    bw.newLine();
                }else {
                    found = true;
                }
            }
            br.close();
            bw.close();
            if (inputfile.delete()){
                tempfile.renameTo(inputfile);
                if (found){
                    System.out.println("Student deleted successfully");
                }else {
                    System.out.println("Student not found");
                }
            }else {
                System.out.println("Couldn't update file");
            }
        }catch (IOException e){
            System.out.println("Error while handling student.");
        }
    }
    public void updateStudent(int updateID, String newName, int newAge, String newCourse){
        boolean found = false;

        try {
            File inputFile = new File("students.txt");
            File tempFile = new File("temp.txt");

            BufferedReader br = new BufferedReader(new FileReader(inputFile));
            BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile));

            String line;

            while ((line= br.readLine())!=null){
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                if (id==updateID){
                    Student updatedStudent = new Student(updateID, newName, newAge, newCourse);

                    bw.write(updatedStudent.toString());
                    bw.newLine();
                    found=true;
                }else {
                    bw.write(line);
                    bw.newLine();
                }
            }
            br.close();
            bw.close();

            if(inputFile.delete()){
                tempFile.renameTo(inputFile);
                if (found){
                    System.out.println("Student update successfully");
                }else {
                    System.out.println("Student not found");
                }
            }
        }catch (IOException e){
            System.out.println("Error while updating student");
        }
    }

    public boolean studentExists(int searchID){
        try{
            BufferedReader br = new BufferedReader(new FileReader("students.txt"));
            String line;
            while((line= br.readLine())!=null){
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                if (id==searchID){
                    br.close();
                    return true;
                }
            }
            br.close();
        }catch (IOException e){
            System.out.println("Error while cracking student ID");
        }
        return false;
    }
}

