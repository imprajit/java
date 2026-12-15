import java.util.Scanner;
class GroceryItem {
    String itemName;
    double price;
    int quantity;
    void displayItem() {
        System.out.println("\nProduct: " + itemName);
        System.out.println("Price: \u20B9" + price);
        System.out.println("Quantity: " + quantity);
        if (quantity > 0) {
            System.out.println("Status: Available");
        } else {
            System.out.println("Status: Out of Stock");
        }
    }
}
class  Grocery{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("How many products are there in the store? ");
        int totalProducts = scan.nextInt();
        scan.nextLine();
        GroceryItem[] items = new GroceryItem[totalProducts];
        for (int i = 0; i < totalProducts; i++) {
            items[i] = new GroceryItem();
            System.out.println("\nEnter details for product " + (i + 1));
            System.out.print("Product name: ");
            items[i].itemName = scan.nextLine();
            System.out.print("Price: ");
            items[i].price = scan.nextDouble();
            System.out.print("Quantity: ");
            items[i].quantity = scan.nextInt();
            scan.nextLine();
        }
        System.out.println("\n========== STORE INVENTORY ==========");
        for (int i = 0; i < totalProducts; i++) {
            items[i].displayItem();
        }
        System.out.println("\nTotal products in store: " + totalProducts);
        scan.close();
    }
}