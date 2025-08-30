package org.com.megha.OOP;

public class PayrollSystem {
    public static void main(String[] args) {

        // Create objects of subclasses
        FullTimeEmployee emp1 = new FullTimeEmployee(201, "Megha", 50000);
        PartTimeEmployee emp2 = new PartTimeEmployee(202, "Anamika", 20, 1000);

        // Calculate salaries (Polymorphism in action)
        emp1.calculateSalary();
        emp2.calculateSalary();

        // Display employee details
        emp1.displayEmployeeDetails();
        emp2.displayEmployeeDetails();
    }
}
