
package pkgstatic;

public class Static 
{
    
    int roll;
    static String college = "ABC College";

    Static(int r) {
        roll = r;
    }

    void display() {
        System.out.println("Roll No: " + roll);
        System.out.println("College: " + college);
    }



    public static void main(String[] args)
    {
       Static s1 = new Static(1);
        Static s2 = new Static(2);

        s1.display();
        s2.display();

    }
    
}
