 

class ElectricityBill{
    private String consumerName;
    private int unitsConsumed;
    
    public ElectricityBill(String consumerName, int unitsConsumed){
        this.consumerName= consumerName;
        this.unitsConsumed= unitsConsumed;
    }
    
    public void setUnits(int units){
        if(units >= 0){
            this.unitsConsumed= unitsConsumed;
        }
    }
    
    public String getConsumerName(){
        return consumerName;
    }
    public int getUnits(){
        return unitsConsumed;
    }
    
    public double calculateBill(){
        double bill;
        
        if(unitsConsumed <= 100){
            bill= unitsConsumed *5;
            
        }else{
            bill= (100 * 5) + ((unitsConsumed - 100) *8);
            
        }
        return bill;
    }
    
}
