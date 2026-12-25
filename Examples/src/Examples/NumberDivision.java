
package Examples;
import java.util.Scanner;
import java.util.InputMismatchException;
public class NumberDivision 
{
  public static int quotientValue(int first_num , int second_num)
  {
      return first_num / second_num;
  }
 Scanner scn = new Scanner (System.in);
 public  void OperationHere()
 {
     try
     {
         System.out.println("Enter First Number");
         int f_num = scn.nextInt();
         System.out.println("Enter Secind Number");
         int s_num = scn.nextInt();
         int result = quotientValue (f_num , s_num);
         System.out.println("RESULT :" +result);
     }
     catch (InputMismatchException ie)
     {
         System.err.printf("%n Exception Occur because of string : %s%n",ie);
         System.out.println("Must Enter Integer. Try Again");
     }
     catch(ArithmeticException ae)
     {
         System.out.println("Its Arithmetic Exception:"+ae.getMessage());
         ae.printStackTrace();
         System.out.println("Divide by zero is invalid. Try Again with non-zero numbers.");
     }
 }
 public static void main(String[] args) 
 {
        NumberDivision nd = new NumberDivision();
        nd.OperationHere();
 }      
}
