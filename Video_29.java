import java.util.*;
public class Video_29 {
    public static void main(String args[]) {
        // First Problem
        /*
         * float marks[]={45.5f,67.8f,89.5f,76.4f,66.5f};
         * float sum=0;
         * for(float var:marks){
         * sum=sum+var;
         * }
         * System.out.println("The sum ="+sum);
         */

        // Second Problem
        /*
         * float marks[]={45.5f,67.8f,89.5f,76.4f,66.5f};
         * float num=45.5f;
         * boolean i=false;
         * for(float var:marks){
         * if(var==num){
         * i=true;
         * break;
         * }
         * }
         * if(i)
         * System.out.println("Number is present");
         * else
         * System.out.println("Number not present");
         */

        //Adding two matrices of 2x3
        /* 
        int mat1[][]={{1,2,3},{4,5,6}};
        int mat2[][]={{2,4,6},{5,7,9}};
        int sum[][]={{0,0,0},{0,0,0}};
        for(int i=0;i<mat1.length;i++){ //This gives number of rows
            for(int j=0;j<mat1[i].length;j++){ //This gives number of columns
                sum[i][j]=mat1[i][j]+mat2[i][j];
            }
        }
        for(int i=0;i<sum.length;i++){
            for(int j=0;j<sum[i].length;j++){
                System.out.print(sum[i][j]);
                System.out.print(" ");
            }
            System.out.println("");
        }
            */
        

        //Reversing an array
        /* 
        int n;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the length of the array: ");
        n=sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the values of array: ");
        for(int j=0;j<n;j++){
            arr[j]=sc.nextInt();
        }
        for(int i=0;i<n/2;i++){
            int m=arr[i];
            arr[i]=arr[n-i-1];
            arr[n-i-1]=m;
        }
        System.out.println("The reversed array is: ");
        for(int var: arr){
            System.out.println(var);
        }  */


        //Finding maximum element in an array
        /* 
        int n;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the length of the array: ");
        n=sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the values of array: ");
        for(int j=0;j<n;j++){
            arr[j]=sc.nextInt();
        }
        int m=arr[0];
        for(int i=0;i<n;i++){
            if(m>=arr[i]){
                continue;
            }
            else{
                m=arr[i];
            }
        }
        System.out.println("The maximum element in the array is: "+m);
        */


        //Sorting an array
        int n;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the length of the array: ");
        n=sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the values of array: ");
        for(int j=0;j<n;j++){
            arr[j]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n-1;j++){
                if(arr[j]>arr[j+1]){
                    int m=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=m;
                }
            }
        }
        System.out.println("The sorted array is: ");
        for(int var: arr){
            System.out.println(var);
        }





             

    }

}