import java.util.*;
public class userInput3dArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter blocks: ");
        int block = input.nextInt();
        System.out.print("enter row: ");
        int row = input.nextInt();
        System.out.print("enter column: ");
        int col = input.nextInt();
        int [][][] arr = new int[block][row][col];
        //geting input from user
        for(int i=0;i<block;i++){
            for(int j=0;j<row;j++){
                for(int k=0;k<col;k++){
                    System.out.print("enter element for "+(i+1)+" block and "+(j+1)+" row "+(k+1)+" columns: "); 
                    arr[i][j][k]= input.nextInt();
                }
            }
        }
        //traverse array and print in one line
        System.out.println("in one line: ");
        for(int i=0;i<block;i++){
            for(int j=0;j<row;j++){
                for(int k=0;k<col;k++){
                    System.out.print(arr[i][j][k]+" ");
                }
            }
        }
        System.out.println();
        System.out.println("block by block: ");
        //traverse array and print block by block(section)
        for(int i=0;i<block;i++){
            for(int j=0;j<row;j++){
                for(int k=0;k<col;k++){
                    System.out.print(arr[i][j][k]+" ");
                }
            }
            System.out.println();

        }
        
        System.out.println("row by row: ");
        //traverse array and print row by row
        for(int i=0;i<block;i++){
            for(int j=0;j<row;j++){
                for(int k=0;k<col;k++){
                    System.out.print(arr[i][j][k]+" ");
                }
                System.out.println();
            }
        }
        input.close();

    }
}
