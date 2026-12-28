
package mobilebalance;
import java.util.Scanner;
class LowBalanceException extends Exception
{
    public LowBalanceException(String message) 
    {
        super(message);
    }
}


public class MobileBalance 
{
    static void checkBalance(double balance) throws LowBalanceException 
    {
        if (balance < 10)
        {
            throw new LowBalanceException("Low balance! Please recharge.");
        }
        System.out.println("Balance is sufficient.");
    }


    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter mobile balance (Rs): ");
        double balance = sc.nextDouble();

        try 
        {
            checkBalance(balance);
        }
        catch (LowBalanceException e)
        {
            System.out.println("Exception: " + e.getMessage());
        }
        finally 
        {
            sc.close();
            System.out.println("Program ended.");
        }
    }
}
       
    
    

