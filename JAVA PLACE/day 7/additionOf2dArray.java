import java.util.*;
public class additionOf2dArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter no.of rows: ");
        int row = input.nextInt();
        System.out.print("enter no.of columns: ");
        int col = input.nextInt();
        int number1[][] = new int[row][col] ;
        System.out.println("enter element for "+row+" rows and "+col+" columns.");
        System.out.println("for matrix 1: ");
        //geting input for matrix 1
        for(int i=0;i<row;i++){                                                               //row
            for(int j=0;j<col;j++){
                System.out.print("enter element for "+(i+1)+" row and "+(j+1)+" columns: ");              //column
                number1[i][j]=input.nextInt();
            }
        }
        //printing matrix1
        System.out.println("matrix 1: ");
        for(int i=0;i<row;i++){                     //row
            for(int j=0;j<col;j++){
                System.out.print(number1[i][j]+" ");              //column
            }
            System.out.println();
        }
        //geting imput for matrix 2
        int number2[][] = new int[row][col] ;
        System.out.println("enter element for "+row+" rows and "+col+" columns.");
        System.out.println("for matrix 2: ");
        for(int i=0;i<row;i++){                     //row
            for(int j=0;j<col;j++){
                System.out.print("enter element for "+(i+1)+" row and "+(j+1)+" columns: ");              //column
                number2[i][j]=input.nextInt();
            }
        }
        //printing matrix 2
        System.out.println("matrix 2: ");
        for(int i=0;i<row;i++){                     //row
            for(int j=0;j<col;j++){
                System.out.print(number2[i][j]+" ");              //column   
            }
            System.err.println();
        }
        //creating and adding matrix 1 and 2 , then storing them in sum[][]
        int sum[][] = new int[row][col] ;
        System.out.println("sum of element in "+row+" rows and "+col+" columns of matrix1 and matrix 2.");
        for(int i=0;i<row;i++){                     //row
            for(int j=0;j<col;j++){                     //column
                sum[i][j]=number1[i][j]+number2[i][j];
            }   
        }
        //printing sum of matrix 1 and 2
        System.out.println("sum matrix 1 and matrix2: ");
        for(int i=0;i<row;i++){                     //row
            for(int j=0;j<col;j++){
                System.out.print(sum[i][j]+" ");              //column 
            }
            System.out.println();
        }
        input.close();
    }
}
