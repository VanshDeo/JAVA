public class Video_33{
    /*
    static int sum(int a,int b){
        return a+b;

    }
    static int sum(int a,int b,int c){
        return a+b+c;
    } 

    static int sum(int a,int b,int c,int d){
        return a+b+c+d;
    } 
        */
    static int sum(int ...arr){
        //The passed variables will be available as arrays and then we ca simply add them or do any other operation.
        int sum1=0;
        for(int a:arr){
            sum1+=a;
        }
        return sum1;
    }
    
    public static void main(String args[]){
        System.out.println("Welcome to Varargs Tutorial");
        System.out.println("The sum of 2 and 3 is"+sum(2,3));
        System.out.println("The sum of 2,3 and 5 is"+sum(2,3,5));
        System.out.println("The sum of 2,3,5,6 is "+sum(2,3,5,6));
    }
}