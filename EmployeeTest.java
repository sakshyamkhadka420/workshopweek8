//Sakshyam Khadka 

public class EmployeeTest{
    public static void main(String[] args){
        Employee emp= new Employee(45000);
        
        System.out.println("Basic Salary: " + emp.getBasicSalary());
        System.out.println("Gross Salary: " + emp.calculateGrossSalary());
    }
}
