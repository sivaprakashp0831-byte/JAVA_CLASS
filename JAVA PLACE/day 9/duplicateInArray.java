import java.util.*;
public class duplicateInArray {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("enter size: ");
        int length = input.nextInt();
        final int number[]=new int[length];
        for(int i=0;i<length;i++){
            System.out.print("element: ");
            number[i]=input.nextInt();
        }
        int temp[]=number;
        for(int j=0;j<length;j++){
            int count=1;
            if(temp[j]==0){
                continue;
            }
            for(int k=j+1;k<length;k++){
                if(temp[j]==temp[k]){
                    count++;
                    temp[j]=0;
                }
            }
            if(count>1){
                System.out.println(number[j]+":"+count);
            }
        }
        input.close();
    }
}
