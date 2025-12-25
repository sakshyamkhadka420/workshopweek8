//Sakshyam Khadka 

class Patient{
    private String patientName;
    private int age;
    private int daysAdmitted;
    private double dailyCharge;
    
    public Patient(String patientName, int age, int daysAdmitted, double dailyCharge){
        this.patientName= patientName;
        this.age= age;
        this.daysAdmitted= daysAdmitted;
        this.dailyCharge= dailyCharge;
    }
    
    public void setDaysAdmitted(int daysAdmitted){
        if(daysAdmitted > 0){
            this.daysAdmitted= daysAdmitted;
        }
    }
    
    public int getDaysAdmitted(){
        return daysAdmitted;
    }
    
    public String getPatientName(){
        return patientName;
    }
    
    public int age(){
        return age;
    }
    
    public double calculateTotalBill(){
        double total= daysAdmitted * dailyCharge;
        
        if(daysAdmitted > 7){
            total = total - (0.10 * total);
        }
        return total;
    }
    
    public void displayDetails(){
        System.out.println("Patient Name: " + patientName);
        System.out.println("Patient Age: " +age);
        System.out.println("Days Admitted: " + daysAdmitted);
        System.out.println("Daily Charge: " + dailyCharge);
        
    }
}
