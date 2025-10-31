import java.util.*;

public class Arrays {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array :");
        int n = sc.nextInt();
        int marks[] = new int[n];
        System.out.println("Enter marks of 5" + n + " students");
        for (int i = 0; i < n; i++) {
            System.out.println("Enter the marks: ");
            marks[i] = sc.nextInt();
        }
    System.out.println("Marks of all the students: ");
        for (int i = 0; i < n; i++) {
            System.out.println(marks[i]);
        }

    }
}
