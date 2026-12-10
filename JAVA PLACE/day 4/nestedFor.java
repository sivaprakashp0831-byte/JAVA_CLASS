public class nestedFor {
    public static void main(String[] args) {
        for(int i=1;i<=3;i++){
            for(int j=1;j<=3;j++){       //fully execute for each interation of outer loop
                System.out.println(i+" "+j+" ");
            }
        }
        System.out.println("-----------------------------------------");
        for (int i=1;i<=3;i++){
            for(int j=1;j<=3;j++){
                System.out.println(j);
            }
        }
        System.out.println("-----------------------------------------");
    }
}
