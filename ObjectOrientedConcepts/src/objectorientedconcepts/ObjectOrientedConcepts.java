
package objectorientedconcepts;

public class ObjectOrientedConcepts
{
    
    String id,name,gender,address;
    float age;
    
    //parameterized constructor 
    
    Person (String id , String name , String gender , String address , float age)
    {
        this.id = id;
        this.name = name ;
        this.gender = gender ;
        this.address = address;
        this.age = age ;
    }
    
    // method to display that things
     void displayInfo()
     {
         System.out.println("ID :" +id);     
         System.out.println("Name :" +name);
         System.out.println("Gender :" +gender);
         System.out.println("Address :"+address);
         System.out.println("Age :"+age);
         
    }//end of method
} // end of class 
   
    public static void main(String[] args)
    {
     
    }
    

