import java.util.*;
import CIE.*;
import SEE.*;

public class FinalMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no of student ");
        int n = sc.nextInt();
        Personal[] p = new Personal[n];
        Internals[] i = new Internals[n];
        External[] e = new External[n];
        for (int s = 0; s < n; s++) {
            sc.nextLine();
            System.out.println("Enter the details of student " + (s + 1) + ":");
            System.out.println("USN: ");
            String usn = sc.nextLine();
            System.out.println("Name: ");
            String name = sc.nextLine();
            System.out.println("Semester: ");
            int sem = sc.nextInt();
            int[] inMarks = new int[5];
            System.out.println("Enter 5 internal marks:");
            for (int j = 0; j < 5; j++) {
                System.out.println("Enter Internal marks for subject " + (j + 1) + ":");
                inMarks[j] = sc.nextInt();
            }
            int[] seeMarks = new int[5];
            System.out.println("Enter 5 SEE marks:");
            for (int j = 0; j < 5; j++) {
                System.out.println("Enter SEE marks for subject " + (j + 1) + ":");
                seeMarks[j] = sc.nextInt();
            }
            p[s] = new Personal(usn, name, sem);
            i[s] = new Internals(inMarks);
            e[s] = new External(usn, name, sem, seeMarks);

        }
        System.out.println("Final marks:");
        for (int s = 0; s < n; s++) {
            p[s].display();
            System.out.println("Final marks in 5 courses ");
            for (int j = 0; j < 5; j++) {
                int finalMarks = (i[s].internalMarks[j] + e[s].seeMarks[j]);
                System.out.println(finalMarks + "\t");
            }
            System.out.println("\n");
        }
        sc.close();

    }
}