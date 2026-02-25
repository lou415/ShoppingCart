package ShoppingCartLab;
import java.util.Scanner;
public class ShoppingCartManager {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Customer's Name:");
        String name = scanner.nextLine();

        System.out.println("Enter Today's Date:");
        String date = scanner.nextLine();

        System.out.println();

        ShoppingCart cart1 = new ShoppingCart(name, date);

        System.out.println("Customer Name: " + cart1.getCustomerName());
        System.out.println("Today's Date: " + cart1.getDate());
        System.out.println();

        char userOption;
        String options = "adcioq";
        do {
            printMenu(cart1);
            System.out.println("Choose an option:");
            userOption = scanner.next().charAt(0);
            while(!options.contains(String.valueOf(userOption))){
                System.out.println("Choose an option:");
                userOption = scanner.next().charAt(0);
            }

            if(userOption != 'q'){
                executeMenu(userOption, cart1, scanner);
            }
        } while (userOption != 'q');


        scanner.close();
    }

    public static void printMenu(ShoppingCart cart){
            System.out.println("MENU");
            System.out.println("a - Add item to cart");
            System.out.println("d - Remove item from cart");
            System.out.println("c - Change item quantity");
            System.out.println("i - Output items' descriptions");
            System.out.println("o - Output shopping cart");
            System.out.println("q - Quit");
            System.out.println();
    }

    public static void executeMenu(char userChoice, ShoppingCart userCart, Scanner scanner){
        switch (userChoice) {
            case 'a':
                scanner.nextLine(); // consume leftover newline from menu input
                System.out.println("ADD ITEM TO CART");
                System.out.println("Enter the item name:");
                String addName = scanner.nextLine();
                System.out.println("Enter the item description:");
                String addDesc = scanner.nextLine();
                System.out.println("Enter the item price:");
                int addPrice = scanner.nextInt();
                System.out.println("Enter the item quantity:");
                int addQty = scanner.nextInt();
                System.out.println(); // NEW CHANGE
                userCart.addItem(new ItemToPurchase(addName, addDesc, addPrice, addQty));
                break;
            case 'd':
                scanner.nextLine(); // consume leftover newline from menu input
                System.out.println("REMOVE ITEM FROM CART");
                System.out.println("Enter name of item to remove:");
                String removeName = scanner.nextLine();
                userCart.removeItem(removeName);
                System.out.println();
                break;
            case 'c':
                scanner.nextLine(); // consume leftover newline from menu input
                System.out.println("CHANGE ITEM QUANTITY");
                System.out.println("Enter the item name:");
                String modName = scanner.nextLine();
                System.out.println("Enter the new quantity:");
                int modQty = scanner.nextInt();
                ItemToPurchase modItem = new ItemToPurchase();
                modItem.setName(modName);
                modItem.setQuantity(modQty);
                userCart.modifyItem(modItem);
                System.out.println();
                break;
            case 'i':
                System.out.println("OUTPUT ITEMS' DESCRIPTIONS");
                userCart.printDescriptions();
                System.out.println();
                break;
            case 'o':
                System.out.println("OUTPUT SHOPPING CART");
                userCart.printTotal();
                break;
        }
    }
}