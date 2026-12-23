
package person_info;

public class Person_Info
{

     
    String id,name,gender,address;
    float age;
    //parameterized constructor 
    
     public Person_Info (String id , String name , String gender , String address , float age)
    {
        this.id = id;
        this.name = name ;
        this.gender = gender ;
        this.address = address;
        this.age = age ;
    }
    
    // method to display that things
      public void displayInfo()
     {
         System.out.println("ID :" +id);     
         System.out.println("Name :" +name);
         System.out.println("Gender :" +gender);
         System.out.println("Address :"+address);
         System.out.println("Age :"+age);
         
    }//end of method
     public static void main(String[] args) 
    {
        // TODO code application logic here
    }
} // end of class 

    
    

