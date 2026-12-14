import java.util.Scanner;
public class matrixTranspose {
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
        int tra[][] = new int[col][row];
        System.out.println("----------------------------");
        System.out.println("Normal: ");
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                System.out.print(number[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("----------------------------");
        System.out.println("Transpose1: ");
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                tra[j][i]=number[i][j];
            }
        }
        for(int i=0;i<col;i++){
            for(int j=0;j<row;j++){
                System.out.print(tra[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("----------------------------");
        System.out.println("Transpose2: ");
        for(int i=0;i<col;i++){
            for(int j=0;j<row;j++){
                tra[i][j]=number[j][i];
                 System.out.print(tra[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("----------------------------");
        System.out.println("Transpose3: ");
        
        for(int i=0;i<col;i++){
            for(int j=0;j<row;j++){
                System.out.print(number[j][i]+" ");
            }
            System.out.println();
        }
        
        input.close();
    }   
}

