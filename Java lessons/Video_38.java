//In one code we can have only one access modifier
class Employee1{
     int id;
     int salary;
     String name;
     public void printDetails(){
        System.out.println("Employee id is -"+id);
        System.out.println("The employe name is - "+name);
     }
     public int getsalary(){
        return salary;
     }
}
public class Video_38 {
    public static void main(String[] args) {
        System.out.println("This is our custom class");
        Employee vansh = new Employee();
        Employee aditya = new Employee();
        aditya.id=02;
        aditya.name="AdityaSharma";
        aditya.salary=30000;
         //Instantiating a new Employee object
        // Setting Attributes
        // Object in OOPs = Attributes(Properties) + Methods(Behaviour)
        vansh.id=25;
        vansh.name="VanshDeo";
        vansh.salary=30000;


        int salary1=vansh.getsalary();
        System.out.println("Vansh salary "+salary1);
        // Printing the properties
        /*System.out.println(vansh.id);
        System.out.println(vansh.name);*/
        vansh.printDetails();
        aditya.printDetails();


        int salary=aditya.getsalary();
        System.out.println("Aditya salary "+salary);

    }
}
