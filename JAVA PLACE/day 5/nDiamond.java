import java.util.Scanner;
public class nDiamond {
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter row: ");
        int row = input.nextInt();
        for(int i =1;i<=row;i++){
            //for space
            for(int j = 1;j<=row-i;j++){
                System.out.print(" ");
            }
            //for stars
            for(int k=1;k<=2*i-1;k++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=row-1;i>=1;i--){
            //for space
            for(int j =1;j<=row-i;j++){
                System.out.print(" ");
            }//for stars
            for(int k=1;k<=2*i-1;k++){
                System.out.print("*");
            }
            System.out.println();
        }
        input.close();
    
    }
}
