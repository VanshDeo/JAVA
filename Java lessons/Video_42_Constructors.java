class MyMainEmployee {
    private int id;
    private String name;

    public MyMainEmployee() {
        id = 45;
        name = "VanshDeo";
    }

    public MyMainEmployee(String myname, int i) {
        id = i;
        name = myname;
    }
    
    public MyMainEmployee(String myname) {
        id = 87;
        name = myname;
    }

    public String getname() { // Getter
        return name;
    }

    public void setname(String n) { // Setter
        this.name = n;
    }

    public int getID() {
        return id;
    }

    public void setID(int m) {
        this.id = m;
    }
}

public class Video_42_Constructors {
    public static void main(String[] args) {
        MyMainEmployee vansh = new MyMainEmployee("VanshDeo" );
        // vansh.setname("VanshDeo");
        // vansh.setID(50);
        System.out.println(vansh.getname());
        System.out.println(vansh.getID());

    }

}
