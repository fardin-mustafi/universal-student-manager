import java.io.*;
import java.util.*;

public class StudentManager {
    static Scanner sc = new Scanner(System.in);
    static final String DATA = "students.csv";

    public static void main(String[] args) throws Exception {
        while (true) {
            System.out.println("\n=== Universal Student Manager (Java) ===");
            System.out.println("1. Add Student Result");
            System.out.println("2. View Raw Data");
            System.out.println("3. Exit");
            System.out.print("Choose: ");
            int ch = sc.nextInt(); sc.nextLine();

            if (ch == 1) add();
            else if (ch == 2) view();
            else break;
        }
    }

    static void add() throws Exception {
        FileWriter fw = new FileWriter(DATA, true);
        System.out.print("Student ID: ");
        String id = sc.nextLine();
        System.out.print("Marks: ");
        int m = sc.nextInt(); sc.nextLine();
        fw.write(id + "," + m + "\n");
        fw.close();
        System.out.println("Saved. Run C++ engine to calculate GPA.");
    }

    static void view() throws Exception {
        File f = new File(DATA);
        if (!f.exists()) { System.out.println("No data."); return; }
        BufferedReader br = new BufferedReader(new FileReader(f));
        String line;
        while ((line = br.readLine()) != null) System.out.println(line);
        br.close();
    }
}
