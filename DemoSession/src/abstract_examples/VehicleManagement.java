
package abstract_examples;
import test.Vehicle;
/*abstract class Vehicle
{
    abstract void registerVehicle();
    abstract void listVehicle();
    abstract void dispatchVehicle();
     /* void display()
    {
        System.out.println("Display Nothing");
    }*/
    


public class VehicleManagement extends Vehicle
{
    @Override
    public void dispatchVehicle()
    {
      System.out.println("Dispatched Successfully");
    }
    @Override
    public void listVehicle()
    {
        System.out.println("Vehicle is listed ");
    }
    @Override
    public void registerVehicle()
    {
       System.out.println("Vehicle Registered successfully");
    }
    public static void main (String[] args)
    {
        VehicleManagement Vm = new VehicleManagement ();
        Vm.registerVehicle();
        Vm.listVehicle();
        Vm.dispatchVehicle();
    }
}
