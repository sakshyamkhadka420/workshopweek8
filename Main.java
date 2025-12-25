//Sakshyam Khadka 

public class Main{
    public static void main(String[] args){
        
    ElectricityBill eb= new ElectricityBill("Garver", 150);
    
    System.out.println("Consumer Name: " + eb.getConsumerName());
    System.out.println("Units Consumed: " + eb.getUnits());
    System.out.println("Total Bill Amount: " + eb.calculateBill());
    
    } 
}
