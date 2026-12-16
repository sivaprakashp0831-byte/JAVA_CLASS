import java.util.*;
public class removeAdjacent {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        String str =input.nextLine();
        StringBuilder s = new StringBuilder(str);
        for(int i =0;i<s.length();i++){
            for(int j=i+1;j<s.length();j++){
                if(s.charAt(i)==s.charAt(j)){
                    s=s.delete(i,j+1);
                }
            }
        }
            
        System.out.println(s);
        input.close();

    }
}
