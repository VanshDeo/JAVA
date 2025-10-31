public class Video_27{
    public static void main(String args[]){
        int marks[]={90,87,58,84,76};
        System.out.println(marks.length);
        String name[]={"Vansh","Ashmit","Khushi"};
        System.out.println(name.length);
        System.out.println(name[2]);
        System.out.println("Using for each loop to print the whole array");
        for(int var: marks){
            System.out.println(var);
        }
        for(String var1: name){
            System.out.println(var1);
        }
    }
}