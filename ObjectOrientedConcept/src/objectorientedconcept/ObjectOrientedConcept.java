
package objectorientedconcept;
public class ObjectOrientedConcept 
{
interface Vehicle
{
    void start();
    void stop();
}
class Car implements Vehicle
{
    @Override
    public void start()
    {
        System.out.println("Car Starts");
    }
     @Override
    public void stop()
    {
        System.out.println("Car Stops");
    }
}
class Bus implements Vehicle
{
     @Override
    public void start()
    {
        System.out.println("Bus Starts");
    }
     @Override
   public void stop()
    {
        System.out.println("Bus Stops");
    }  
}
public class InterfaceExample 
{
    public static void main(String[] args) {
        Car c=new Car();
        c.start();
        c.stop();
        Bus b=new Bus();
        b.start();
        b.stop();
    }  
}
   
    public static void main(String[] args)
    {
        
    }
    
}
