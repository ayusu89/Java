
package Teacher_Info;

import person_info.Person_Info;


public class Teacher  extends Person_Info
{
    // constructor
    
     public Teacher (String id , String name , String gender , String address , float age)
    {
        // method to call parent class 
        super (id ,name , gender , address , age );
    }
    
}
