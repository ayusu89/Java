
package employee;
import java.io.IOException;
import java.io.PrintStream;

public class Employee {

    // Public instance variable
    public String name;

    // Private instance variable
    private double salary;

    // Constructor
    public Employee(String empName) {
        name = empName;
    }

    // Method to assign salary
    public void setSalary(double empSal) {
        salary = empSal;
    }

    // Method to print employee details
    public void printEmp() {
        System.out.println("name   : " + name);
        System.out.println("salary : " + salary);
    }

    // Main method
    public static void main(String args[]) {
        Employee empOne = new Employee("Ram");

        empOne.setSalary(1000);
        empOne.printEmp();
    }
}
