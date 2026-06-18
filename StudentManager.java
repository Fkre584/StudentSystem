import java.io.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;
public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();
    private Scanner input = new Scanner(System.in);
    private static final String FOLDER = "student_data";
    private static final String FILE_OBJ = FOLDER + "/students.dat";
    private static final String FILE_TEXT = FOLDER + "/students.txt";
    private static final String FILE_BIN = FOLDER + "/students.bin";
    private static final String BACKUP = FOLDER + "/backup.dat";
    public static void main(String[] args) {
        StudentManager app = new StudentManager();
        app.start();
    }
    public StudentManager() {
        createFolder();
        loadData();
    }
    private void start() {
        while (true) {
            System.out.println("\n=== STUDENT SYSTEM ===");
            System.out.println("1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Show All Students");
            System.out.println("6. Report");
            System.out.println("7. Save Text File");
            System.out.println("8. Save Binary File");
            System.out.println("9. Read Binary File");
            System.out.println("10. File Info");
            System.out.println("11. Backup");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            String choice = input.nextLine();
            switch (choice) {
                case "1": addStudent(); break;
                case "2": searchStudent(); break;
                case "3": updateStudent(); break;
                case "4": deleteStudent(); break;
                case "5": showStudents(); break;
                case "6": report(); break;
                case "7": saveText(); break;
                case "8": saveBinary(); break;
                case "9": readBinary(); break;
                case "10": fileInfo(); break;
                case "11": backup(); break;
                case "0":
                    System.out.println("Bye!");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
    private void createFolder() {
        File f = new File(FOLDER);
        if (!f.exists()) {
            f.mkdir();
        }
    }
    private void addStudent() {
        try {
            System.out.print("ID: ");
            String id = input.nextLine();
            System.out.print("Name: ");
            String name = input.nextLine();
            System.out.print("Department: ");
            String dept = input.nextLine();
            System.out.print("GPA: ");
            double gpa = Double.parseDouble(input.nextLine());
            students.add(new Student(id, name, dept, gpa));
            saveData();
            System.out.println("Student added!");
        } catch (Exception e) {
            System.out.println("Invalid input");
        }
    }
    private void searchStudent() {
        System.out.print("Enter ID: ");
        String id = input.nextLine();
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) {
                System.out.println(s);
                return;
            }
        }
        System.out.println("Not found");
    }
    private void updateStudent() {
        System.out.print("Enter ID: ");
        String id = input.nextLine();
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) {
                System.out.print("New Name: ");
                s.setName(input.nextLine());
                System.out.print("New Department: ");
                s.setDepartment(input.nextLine());
                System.out.print("New GPA: ");
                s.setGpa(Double.parseDouble(input.nextLine()));
                saveData();
                System.out.println("Updated!");
                return;
            }
        }
        System.out.println("Not found");
    }
    private void deleteStudent() {
        System.out.print("Enter ID: ");
        String id = input.nextLine();
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equalsIgnoreCase(id)) {
                students.remove(i);
                saveData();
                System.out.println("Deleted!");
                return;
            }
        }
        System.out.println("Not found");
    }
    private void showStudents() {
        if (students.isEmpty()) {
            System.out.println("No students");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }
    private void report() {
        if (students.isEmpty()) return;
        double max = students.get(0).getGpa();
        double min = students.get(0).getGpa();
        double sum = 0;
        for (Student s : students) {
            double g = s.getGpa();
            if (g > max) max = g;
            if (g < min) min = g;
            sum += g;
        }
        System.out.println("\n--- REPORT ---");
        System.out.println("Total: " + students.size());
        System.out.println("Highest: " + max);
        System.out.println("Lowest: " + min);
        System.out.println("Average: " + (sum / students.size()));
    }
    private void saveData() {
        try {
            ObjectOutputStream out =
                    new ObjectOutputStream(
                            new FileOutputStream(FILE_OBJ));
            out.writeObject(students);
            out.close();
        } catch (Exception e) {
            System.out.println("Save error");
        }
    }
    @SuppressWarnings("unchecked")
    private void loadData() {
        try {
            File f = new File(FILE_OBJ);
            if (!f.exists()) return;
            ObjectInputStream in =
                    new ObjectInputStream(
                            new FileInputStream(f));
            students = (ArrayList<Student>) in.readObject();
            in.close();
        } catch (Exception e) {
            System.out.println("Load error");
        }
    }
    private void saveText() {
        try {
            PrintWriter pw = new PrintWriter(FILE_TEXT);
            for (Student s : students) {
                pw.println(s.toText());
            }
            pw.close();
            System.out.println("Text saved");
        } catch (Exception e) {
            System.out.println("Text error");
        }
    }
    private void saveBinary() {
        try {
            DataOutputStream dos =
                    new DataOutputStream(
                            new FileOutputStream(FILE_BIN));
            dos.writeInt(students.size());
            for (Student s : students) {
                dos.writeUTF(s.getId());
                dos.writeUTF(s.getName());
                dos.writeUTF(s.getDepartment());
                dos.writeDouble(s.getGpa());
            }
            dos.close();
            System.out.println("Binary saved");
        } catch (Exception e) {
            System.out.println("Binary error");
        }
    }
    private void readBinary() {
        try {
            DataInputStream dis =
                    new DataInputStream(
                            new FileInputStream(FILE_BIN));
            int count = dis.readInt();
            System.out.println("\n--- Binary Data ---");
            for (int i = 0; i < count; i++) {
                System.out.println(
                        dis.readUTF() + " | " +
                        dis.readUTF() + " | " +
                        dis.readUTF() + " | GPA: " +
                        dis.readDouble());
            }
            dis.close();
        } catch (Exception e) {
            System.out.println("Binary read error");
        }
    }
    private void fileInfo() {
        File f = new File(FILE_OBJ);
        if (!f.exists()) {
            System.out.println("No file yet");
            return;
        }
        System.out.println("Name: " + f.getName());
        System.out.println("Path: " + f.getAbsolutePath());
        System.out.println("Size: " + f.length());
        System.out.println("Last Modified: " + new Date(f.lastModified()));
    }
    private void backup() {
        try {
            BufferedInputStream in =
                    new BufferedInputStream(
                            new FileInputStream(FILE_OBJ));
            BufferedOutputStream out =
                    new BufferedOutputStream(
                            new FileOutputStream(BACKUP));
            int b;
            while ((b = in.read()) != -1) {
                out.write(b);
            }
            in.close();
            out.close();
            System.out.println("Backup done");
        } catch (Exception e) {
            System.out.println("Backup error");
        }
    }
}

