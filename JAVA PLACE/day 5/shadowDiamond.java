import java.util.Scanner;
public class shadowDiamond{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter a row: ");
        int n = input.nextInt();
        
        for(int i=n;i>=1;i--){            //upper rows: part1
            for(int j=1;j<=i;j++){          //left stars of upper row
                System.out.print("*");
            }
            for(int k=1;k<=2*(n-i);k++){    //space in upper row
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){          //right stars of upper row
                System.out.print("*");
            }
            System.out.println();

        }
        for(int i=1;i<=n;i++){              //lower rows: part2
            for(int j=1;j<=i;j++){          //left stars of lower row
                System.out.print("*");
            }
            for(int k=1;k<=2*(n-i);k++){    //space in lower row
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){          //right stars of lower row
                System.out.print("*");
            }
            System.out.println();

        }
        input.close();

    }
}
