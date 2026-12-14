import java.util.Scanner;

public class matrixMultiplication {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter no.of rows in matrix1: ");
        int row = input.nextInt();
        System.out.print("enter no.of columns in matrix1: ");
        int col = input.nextInt();
        int number1[][] = new int[row][col] ;
        System.out.print("enter no.of rows in matrix2: ");
        int row1 = input.nextInt();
        System.out.print("enter no.of columns in matrix2: ");
        int col1 = input.nextInt();
        int number2[][] = new int[row1][col1] ;
       if(col!=row1){
        System.out.println("invalid row and columns, so multiplication can't be performed");
       }
       else{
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
        System.out.println("enter element for "+row+" rows and "+col+" columns.");
        System.out.println("for matrix 2: ");
        for(int i=0;i<row1;i++){                     //row
            for(int j=0;j<col1;j++){
                System.out.print("enter element for "+(i+1)+" row and "+(j+1)+" columns: ");              //column
                number2[i][j]=input.nextInt();
            }
        }
        //printing matrix 2
        System.out.println("matrix 2: ");
        for(int i=0;i<row1;i++){                     //row
            for(int j=0;j<col1;j++){
                System.out.print(number2[i][j]+" ");              //column   
            }
            System.err.println();
        }
        int mul[][] = new int[row][col1] ;
        System.out.println("mul of element in ("+row+","+row1+") rows and ("+col+","+col1+") columns of matrix1 and matrix 2.");
        for(int i=0;i<row;i++){                     //row
            for(int j=0;j<col1;j++){      
                mul[i][j]=0;               //column==
                for(int k=0;k<col;k++){
                    mul[i][j]+=number1[i][k]*number2[k][j];
                }
            }
        }
        //printing substract of matrix 1 and 2
        System.out.println("substract matrix 1 and matrix2: ");
        for(int i=0;i<row;i++){                                     //row
            for(int j=0;j<col1;j++){
                System.out.print(mul[i][j]+" ");              //column 
            }
            System.out.println();
        }
        input.close();
       }
    }
}
