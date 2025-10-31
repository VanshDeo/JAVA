public class Video_32 {

    static void telljoke(){ //This method will not return any value.
        System.out.println("Good Joke");
    }
    static void change(int a){
        a=98;
    }
    static void change1(int arr[]){
        arr[0]=52;
    }


    //Method Overloadng
    static void gm(){
        System.out.println("Good Morning Bro");
    }
    static void gm(int a){
        System.out.println("Good Morning "+a+" Bro");
    }
    static void gm(int a,int b){
        System.out.println("Good Morning "+a+" Bro");
        System.out.println("Good Morning "+b+" Bro");
    }

    public static void main(String args[]){
       // telljoke();
       //Changing the integer
       /* 
       int x=45;
       change(x);
       System.out.println(x);// Integer is not changed as it is called by value.
       */
 

       int marks[]={32,34,45,65,87};
       //Changing the Array
       /* 
       change1(marks);
       System.out.println(marks[0]);// Array will change since it is called by reference.
       */

       gm();
       gm(3000);
       gm(3000,5000);
    }
    
}
