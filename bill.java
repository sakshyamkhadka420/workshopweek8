//Sakshyam Khadka 

public class bill{
    public static void main(String[] args){
        Patient p1= new Patient("Alice", 18, 13, 1600);
        Patient p2= new Patient("Elizabeth", 19, 5, 2100);
    
        System.out.println("Patient 1");
        p1.displayDetails();
        System.out.println("Total Bill: " + p1.calculateTotalBill());

        System.out.println("\nPatient 2");
        p2.displayDetails();
        System.out.println("Total Bill: " + p2.calculateTotalBill());
        
        
    }
}
