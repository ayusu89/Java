
package interfaceexamples;
interface Vehicle
{
    void start();
    void stop();
}
public class interfaceExample 
{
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
}
