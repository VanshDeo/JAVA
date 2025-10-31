class Employee{
    int salary;
String name;
public int getsalary(){
    return salary;
}
public String getname(){
    return name;
}
public void setname(String n){
     name = n;
}
}

class CellPhone{
    public void ringing(){
        System.out.println("Ringing.....");
    }
    public void vibrating(){
        System.out.println("Vibrating.....");
    }
    public void callFriend(){
        System.out.println("Calling Aditya.....");
    }
}
class Square{
    int l;
    public int Area(){
        return l*l;
    }
    public int Perimeter(){
        return 4*l;
    }
}
class Tommy{
    public void Hit(){
        System.out.println("Hitting the enemy");
    }
    public void run(){
        System.out.println("Running.....");

    }
    public void fire(){
        System.out.println("Firing on the enemy");
    }
}
public class Video_39_OOPsQuestions {
    public static void main(String[] args) {
        /* 

        //Problem 1


        Employee vansh = new Employee();
        vansh.setname("Vansh Deo");
        vansh.salary=20;
        System.out.println(vansh.getname());
        System.out.println(vansh.getsalary());


        // Problem 2


        CellPhone redmi = new CellPhone();
        redmi.callFriend();
        redmi.ringing();
        redmi.vibrating();
        


        //  Problem 3

        Square sq = new Square();

        sq.l=5;
        System.out.println(sq.Area());
        System.out.println(sq.Perimeter());
        */

        // Problem 4

        Tommy tom = new Tommy();
        tom.Hit();
        tom.fire();
        tom.run();
    }
}
