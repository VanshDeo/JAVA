public class Video_34 {
    //Using Recursion
    static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        } else {
            return n * factorial(n - 1);
        }
    }
    //Taking iterative approach
    static int fact(int x){
        int f=1;
        for(int i=x;i>=1;i--){
            f=f*i;
        }
        if(x==0 || x==1){
            return 1;
        }
        else{
            return f;
        }
    }

    public static void main(String args[]) {
        System.out.println(factorial(0));
        System.out.println(fact(0));
    }

}
