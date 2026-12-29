
import java.util.InputMismatchException;
import java.util.Scanner;

public class ProductBilling{

    void calculateBill(double price, int quantity) {

        if (price <= 0) {
            throw new IllegalArgumentException(
                "Product price must be greater than zero"
            );
        }

        if (quantity < 0) {
            throw new IllegalArgumentException(
                "Quantity cannot be negative"
            );
        }

        if (quantity == 0) {
            System.out.println(
                "Please select at least one product!"
            );
        } 
        else {
            double total = price * quantity;

            System.out.println("Total Amount: " + total);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ProductBilling product = new ProductBilling();

        try {
            System.out.print("Enter product price: ");
            double price = sc.nextDouble();

            System.out.print("Enter quantity: ");
            int quantity = sc.nextInt();

            product.calculateBill(price, quantity);
        }
        catch (InputMismatchException e) {
            System.out.println("Please enter numeric values!");
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
