import java.util.*;
public class learn2dArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //get row and column
        System.out.print("enter row: ");
        int row = input.nextInt();
        System.out.print("enter column: ");
        int col = input.nextInt();
        int number[][] = new int[row][col] ;
        System.out.println("enter element for "+row+" rows and "+col+" columns.");
        for(int i=0;i<row;i++){                     //row
            for(int j=0;j<col;j++){
                System.out.print("enter element for "+(i+1)+" row and "+(j+1)+" columns: ");              //column
                number[i][j]=input.nextInt();
            }
        }
        // for printing each element one by one
        for(int i=0;i<row;i++){                     
            for(int j=0;j<col;j++){
                System.out.println((i+1)+" row and "+(j+1)+" columns is: "+number[i][j]);               
            }
        }
        //for printing elements in line by  line
        System.out.println("print all element in line by line: ");
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                System.out.print(number[i][j]+" ");
            }
            System.out.println();
        }
        //for print in one line
        System.out.println("print all element in one: ");
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                System.out.print(number[i][j]+" ");
            }
        }
        System.out.println();
        //whole array
        System.out.println("whole array: "+Arrays.deepToString(number));
        input.close();




    }
}
