
package abstractdata;


public abstract class AbstractData
{
    abstract void register_vehicle();
    abstract void list_vehicle();
    abstract void dispatch_vehicle();
}
   @override 
    void register_vehicle()
    {
        System.out.println("Vehicle Registered Successfully");
    }
    @override
    void list_vehicle()
    {
        System.out.println("Vehicle listed Successfully ");
    }
    @override 
    void dispatch_vehicle()
    {
        System.out.print("Vehicle Dispatched Successsfully");
    }
     public static void main(String[] args)
    {
        VehicleManagement Vm = new VehicleManagement();
        Vm.register_vehicle();
        Vm.list_vehicle();
        Vm.dispatch_vehicle();
    }
    
}
   

