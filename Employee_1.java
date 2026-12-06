// Create a Java class Employee with attributes for ID, name, and salary, and 
// implement a method to display the details of the employee with the highest salary from an array of objects

class Employee{
    int ID;
    String Name;
    double Salary;

    Employee(int ID, String Name, double Salary){
        this.ID = ID;
        this.Name = Name;
        this.Salary = Salary;
    }

    void display(){
        System.out.println("ID is: " + ID);
        System.out.println("Name is: " + Name);
        System.out.println("Salary is: " + Salary);
        
    }

}

public class Employee_1 {
    public static void main(String[] args) {
        
        Employee [] e = {
            new Employee(1, "Job", 25000.),
            new Employee(2, "Argha", 15000),
            new Employee(2, "Aarm", 95000),
        };

        Employee high = e[0];

        for (Employee x : e){
            if (x.Salary > high.Salary)
                high = x;
        }

        System.out.println("Highest Salary Employee: ");
        high.display();

    }
}
