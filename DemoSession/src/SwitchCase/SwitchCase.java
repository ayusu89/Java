
package SwitchCase;
import java.util.Scanner;
import abstract_examples.VehicleManagement; 

public class SwitchCase
{
 public static void main (String [] args )
 {
     Scanner scn = new Scanner (System.in);
    // creating object of Vehicle Management to access its methods
     VehicleManagement vm  = new VehicleManagement();
     int choice = 0;
     String name = null;
     float price = 0 ;
     String type = null;
     System.out.println("** Vehicle Management **");
     System.out.println("1. Add Vehicle");
     System.out.println("2. View Vehicle");
     System.out.println("Dispatch Vehicle");
     System.out.println("Enter the number of choices you had from 1 to 3");
     //took the user choice 
     choice = scn.nextInt();
     scn.nextLine(); //Clears the leftovers 
     switch(choice)
     {
         case 1:
     
     System.out.println("Enter the venicle name");
     name = scn.nextLine();
     System.out.println("Enter the vehicle price");
     price = scn.nextFloat();
     System.out.println("Enter your Vehicle Type ");
     System.out.println(" Vehicle Registerged Successfully ");
     type = scn.nextLine();
     
         case 2 :
            System.out.println("** List Of Vehicle **");
            System.out.println("Vehicle name :" +name );
            System.out.println("Vehicle price :"+price);
            System.out.println("Vehicle Type :" +type);
            break;
              
         case 3 :
             System.out.println("Vehicle Dispatcched Successfully");
             break;
             
         default :
             System.out.println("Invalid Choice!");
             break;
     }
    scn.close();
 }
}
