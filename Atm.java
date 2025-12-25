//Sakshyam Khadka 

public class Atm{
    public static void main(String[] args){
        BankAccount ba= new BankAccount(130690, 400000, "John");
        
        ba.deposit(20000);
        ba.withdraw(45000);
        
        System.out.println("current balance: " + ba.getBalance());
        
    }
}
