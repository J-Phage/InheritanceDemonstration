//Base class
class Employee{
    String name;
    int id;
    double salary;

    //Method to display employee details
    void displayEmployee(){
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: $" + salary);
    }
}

//Derived class
class Manager extends Employee{
    String department;

    //Method to display manager details
    void displayManager(){

        //Display Employee details from parent class
        displayEmployee();
        System.out.println("Department: " + department);
    }
}

//Main class
public class InheritanceExample {
    public static void main (String[] args){

        //create object of manager
        Manager m1 = new Manager();

        //Assign values
        m1.id = 101;
        m1.name = "Joshua";
        m1.salary = 70000;
        m1.department = "Sales";

        //Display details
        System.out.println("Manager Details: ");
        m1.displayManager();
    }
}
