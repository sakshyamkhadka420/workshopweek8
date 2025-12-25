//Sakshyam Khadka
class BankAccount{
    private int accountNumber;
    private double balance;
    private String name;
    
    public BankAccount(int accountNumber, double balance, String name){
        
        this.accountNumber= accountNumber;
        this.balance= balance;
        this.name= name;
    }
    
    public double getBalance(){
        return balance;
    }
    
    public void deposit(double amount){
        if(amount > 0){
            balance+= amount;
            System.out.println("Deposit Successful: " + amount);
        }else{
            System.out.println("Invalid amount");
        }
    }
    
    public boolean withdraw(double amount){
        if(amount > 0 && amount <= balance){
            balance -= amount;
            System.out.println("Withdraw Successful: " + amount);
            return true;
        }else{
            System.out.println("Withdraw Failed");
            return false;
        }
    }
}
