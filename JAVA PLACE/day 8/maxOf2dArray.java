import java.util.Scanner;

public class maxOf2dArray {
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
        //max value of Array
        int max=number[0][0];
        for(int i=0;i<row;i++){                     //row
            for(int j=0;j<col;j++){
                if(number[i][j]>max){
                    max=number[i][j];
                }
            }
        }
        //min value of Array
        System.out.println("largest number: "+max);
        int min=number[0][0];
        for(int i=0;i<row;i++){                     //row
            for(int j=0;j<col;j++){
                if(number[i][j]<min){
                    min=number[i][j];
                }
            }
        }
        
        System.out.println("lowest number: "+min);
        input.close();
    }

}
