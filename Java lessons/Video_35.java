public class Video_35{
    // Recursion to print n natural numbers
    /* 
    static int sum(int n){
        //Base Condition for recursion
        if(n==0)
        return 0;
        else
        return n+sum(n-1);
    }
        */
    //Fibonacci Series
    /* 
    static void Fibonacci(int n){
        int a=0,b=1;
        int f=0;
        System.out.println("The Fibonacci Series is:");
        System.out.print(a+","+b);
        for(int i=0;i<n-2;i++){
            f=a+b;
            System.out.print(","+f);
            a=b;
            b=f;
            
        }
    }
        */
    //Using Recursion for Fibonacci
    /*  
    static int Fib(int n){
        if(n==1){
            return 0;
        }
        else if(n==2){
            return 1;
        }
        else{
            return Fib(n-1)+Fib(n-2);
        }
    }
        */
    //Repeating a number using recursion
    static int repeat(int n){
        while(true){
            System.out.println(n);
        }
    }
    public static void main(String args[]){
        //System.out.println(sum(10));
        //Fibonacci(5);
        //System.out.println("\n"+Fib(5));
        System.out.println(repeat(4));
    }
}