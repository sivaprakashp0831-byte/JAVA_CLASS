import java.util.Scanner;
public class eleBill {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("units: ");
        int units = input.nextInt();    
        double bill;
        if (units<0){
            System.out.println("invalid");
        }
        else if(units>=0 && units<=100){
            bill=units*1.5;
            System.out.println("bill: "+bill);
        }
        else if(units>100 && units<=200){
            bill=units*2.5;
            System.out.println("bill: "+bill);
        }
        else if(units>200 && units<=300){
            bill=units*3.5;
            System.out.println("bill: "+bill);
        }
        else if(units>300 && units<=400){
            bill=units*4.5;
            System.out.println("bill: "+bill);
        }
        else if(units>400 && units<=500){
            bill=units*5;
            System.out.println("bill: "+bill);
        }
        else if(units>500){
            bill=units*5.5;
            System.out.println("bill: "+bill);
        }
        input.close();
    }
}
