public class Video_31 {
    static int compare(int a,int b){
        int c;
        if(a>b){
            c=a+b;
        }
        else{
            c=a*b;
        }
        return c;
    }
    public static void main(String args[]){
          int x=2,y=12,x1=23,y1=54;
          int c1=compare(x,y);
          int c2=compare(x1,y1);  
          System.out.println(c1);
          System.out.println(c2);       
    }
    
}
