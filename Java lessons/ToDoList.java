import java.util.*;

public class ToDoList {
    static void add(String m[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your tasks");
        for (int i = 0; i < m.length; i++) {
            m[i] = sc.nextLine();
        }
    }

    static void delete(String m[]) {
        System.out.println("Your tasks are :");
        for (int i = 0; i < m.length; i++)
            System.out.println(i + 1 + " " + m[i]);
        Scanner sc = new Scanner(System.in);
        System.out.println("*******************************");
        System.out.println("Which one do you wish to delete?");
        int ch1 = sc.nextInt();
        String m1[] = new String[m.length - 1];
        for (int i = 0; i < m1.length; i++) {
            if (i != ch1 - 1) {
                m1[i] = m[i];
            }
            else{
                m1[i]=m[i+1];
            }
        }

        System.out.println("The new array is");
        for (String ar : m1) {
            System.out.println(ar);
        }
    }

    static void view(String m[]) {
        System.out.println("Your saved tasks are : ");
        System.out.println("**************************");
        for (String ar : m) {
            System.out.println(ar);
        }
        System.out.println("**************************");
    }

    public static void main(String args[]) {
        System.out.println("• Welcome to your To - do List");
        System.out.println("• Here you can see and schedule your daily tasks");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of tasks you want to store");
        int n = sc.nextInt();
        String arr[] = new String[n];
        int ch2 = 1;
        while (ch2 == 1) {
            System.out.println(
                    "Enter what you want to do : \n 1. Add a task \n 2. Remove an existing task \n 3. View Tasks \n 4. Exit");
            int ch = sc.nextInt();
            if (ch == 1) {
                add(arr);
            } else if (ch == 2) {
                delete(arr);
            } else if (ch == 3) {
                view(arr);
            } else if (ch == 4) {
                ch2 = 0;
            }
        }
    }
}
