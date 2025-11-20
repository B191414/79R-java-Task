package TASK1;

public class Employee {

    String employeeName;
    int employeeId;
    double employeeSalary;

    public void addEmployeeDetails(String name, int id, double salary) {
        this.employeeName = name;
        this.employeeId = id;
        this.employeeSalary = salary;
    }
    public String displayDetails() {
        return "Employee Name: " + employeeName + ", Employee ID: " + employeeId + ", Employee Salary: " + employeeSalary;
    }

    public static void main(String args[])
    {
        Employee emp1=new Employee();
        Employee emp=new Employee();
        emp1.addEmployeeDetails("venkatesh", 1414,45000);
        
        emp.addEmployeeDetails("Madesh", 1414,35000);
        System.out.println(emp1.displayDetails());
        System.out.println(emp.displayDetails());

    }    
}
