import java.io.*;

public class StudentFileHandler {

    public static void saveStudent(Student s) {
        try {
            FileWriter fw = new FileWriter("students.txt", true);
            fw.write(s.toFileString() + "\n");
            fw.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String readStudents() {
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader br = new BufferedReader(new FileReader("students.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line).append("\n");
            }
            br.close();
        } catch (Exception e) {
            return "No students found.";
        }
        return sb.toString();
    }
}
