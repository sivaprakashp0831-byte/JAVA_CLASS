public class diamond {
     public static void main(String[] args) {
        for(int i =1;i<=7;i++){
            //for space
            for(int j = 1;j<=7-i;j++){
                System.out.print(" ");
            }
            //for stars
            for(int k=1;k<=2*i-1;k++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=6;i>=1;i--){
            //for space
            for(int j =1;j<=7-i;j++){
                System.out.print(" ");
            }//for stars
            for(int k=1;k<=2*i-1;k++){
                System.out.print("*");
            }
            System.out.println();
        }
    
    }
}
