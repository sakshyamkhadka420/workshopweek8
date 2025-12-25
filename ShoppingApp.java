//Sakshyam Khadka 

public class ShoppingApp{
    public static void main(String[] args){
        ShoppingCart sc= new ShoppingCart("Noodle", 250, 5);
        
        sc.displayCart();
        sc.setQuantity(3);
        System.out.println("Updated Quantity: " + sc.getQuantity());
        
        System.out.println("Total Price: " + sc.calculateTotal());
        System.out.println("Discounted Price (10%): " + sc.calculateDiscountedTotal(10));
        
    }
}
