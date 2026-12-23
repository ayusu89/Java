
package handler_info;
import Student_info.Student_Info;
import Teacher_Info.Teacher;


public class DetailHandler
{
    public static void main (String [] args)
    {
        Student_Info obj = new Student_Info ("Std-001","Ayusa","Female","Sanepa",18);
                
         System.out.println("Student Details :");
         obj.displayInfo();
         
         // For The Teacher 
         
         Teacher tech_obj = new Teacher ("Tech_01","Santosh Bist","Male","Ekantakuna",38);
         
         System.out.println("Teacher Details :");
         tech_obj.displayInfo();
    }
    
}
