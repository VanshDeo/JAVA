import java.util.*;

public class Diagonal {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int a[][] = new int[4][4];
        System.out.println("Enter 16 number");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        int s = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++)
                if (i == j) {
                    s = s + a[i][j];

                }
        }
        System.out.println("Sum of left diagonals=" + s);
    }

}
