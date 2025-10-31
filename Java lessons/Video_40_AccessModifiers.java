class MyEmployee {
    private int id;
    private String name;
    public String getname(){ // Getter
        return name;
    }
    public void setname(String n){ // Setter
        this.name = n;
    }
    public int getID(){
        return id;
    }
    public void setID(int m){
        this.id = m;
    }
}
public class Video_40_AccessModifiers {
    public static void main(String[] args) {
         /* Specifies where the property is accessible.
          * 1. Private
            2. Default
            3. Protected
            4. Public
          */

          /* Getters --> Returns the value 
           * Setters --> Sets the value
          */


          MyEmployee vansh = new MyEmployee();
          //vansh.id=25;
          //vansh.name="VanshDeo"; --> Throws an error due to private access modifier


          vansh.setname("VanshDeo");
          System.out.println(vansh.getname());
          vansh.setID(123);
          System.out.println(vansh.getID());
    }
    
}
