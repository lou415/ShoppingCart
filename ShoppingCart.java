package ShoppingCartLab;
import java.util.ArrayList;

public class ShoppingCart {

    private String customerName;
    private String currentDate;
    private ArrayList<ItemToPurchase> cartItems;

    public ShoppingCart(){
        this.customerName = "none";
        this.currentDate = "January 1, 2016";
        this.cartItems = new ArrayList<ItemToPurchase>();
    }

    public ShoppingCart(String customerName, String currentDate){
        this.customerName = customerName;
        this.currentDate = currentDate;
        this.cartItems = new ArrayList<ItemToPurchase>();
    }

    public String getCustomerName(){
        return customerName;
    }

    public String getDate(){
        return currentDate;
    }

    public void addItem(ItemToPurchase item){
        cartItems.add(item);
    }

    public void removeItem(String CartItem){
        boolean found = false;
        for (int i = 0; i < cartItems.size(); i++){
            if(cartItems.get(i).getName().equals(CartItem)){
                cartItems.remove(i);
                found = true;
                break;
            }
        }

        if(!found){
            System.out.println("Item not found in cart. Nothing removed.");
        }
    }

    public void modifyItem(ItemToPurchase item){
        boolean found = false;
        for(int i = 0; i < cartItems.size(); i++){
            if(cartItems.get(i).getName().equals(item.getName())){
                found = true;
                if(!item.getDescription().equals("none")){
                    cartItems.get(i).setDescription(item.getDescription());
                }
                if(item.getPrice() != 0){
                    cartItems.get(i).setPrice(item.getPrice());
                }
                if(item.getQuantity() != 0){
                    cartItems.get(i).setQuantity(item.getQuantity());
                }
                break;
            }
        }

        if(!found){
            System.out.println("Item not found in cart. Nothing modified.");
        }
    }

    public int getNumItemsInCart(){
        int total = 0;
        for(int i = 0; i < cartItems.size(); i++){
            total += cartItems.get(i).getQuantity();
        }
        return total;
    }

    public int getCostOfCart(){
        int TotalCartCost = 0;
        for(int i = 0; i < cartItems.size(); i++){
            TotalCartCost += cartItems.get(i).getPrice() * cartItems.get(i).getQuantity();
        }
        return TotalCartCost;
    }

    public void printTotal(){
        System.out.println(customerName + "'s Shopping Cart - " + currentDate);
        System.out.println("Number of Items: " + getNumItemsInCart());
        if(cartItems.isEmpty()){
            System.out.println();
            System.out.println("SHOPPING CART IS EMPTY");
        }
        else{
            System.out.println();
            for(int i = 0; i < cartItems.size(); i++){
                ItemToPurchase item = cartItems.get(i);
                System.out.println(item.getName() + " " + item.getQuantity() +
                " @ $" + item.getPrice() + " = $" + (item.getPrice() * item.getQuantity()));
            }
        }
        System.out.println();
        System.out.println("Total: $" + getCostOfCart());
        System.out.println();
    }

    public void printDescriptions(){
        System.out.println(customerName + "'s Shopping Cart - " + currentDate);
        System.out.println();
        System.out.println("Item Descriptions");
        if(cartItems.isEmpty()){
            System.out.println("SHOPPING CART IS EMPTY");
        }
        else{
            for(int i = 0; i < cartItems.size(); i++){
            cartItems.get(i).printItemDescription();
            }
        }
    }
}