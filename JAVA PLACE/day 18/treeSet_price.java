import java.util.*;
public class treeSet_price {
    public static void main(String[] args) {
        TreeSet<Double> prices = new TreeSet();
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of prices: ");
        int n = input.nextInt();
        System.out.println("===Enter "+n+" prices===");
        for(int i =0;i<n;i++){
            System.out.print("Enter Price "+(i+1)+" : ");
            Double price = input.nextDouble();
            prices.add(price);

        }
        System.out.println("Prices in Ascending Order: "+prices);
        System.out.println("Prices in descending Order: "+prices.descendingSet());
        System.out.println("Smallest Price: "+prices.first());
        System.out.println("Largest Price: "+prices.last());


    }
}
