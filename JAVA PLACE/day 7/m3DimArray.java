public class m3DimArray {
    public static void main(String[] args) {
        int [][][] arr = {
            {
                {10,20},
                {30,40}
            },
            {
                {50,60},
                {70,80}
            }
        };
        //traverse array and print in one line
        System.out.println("in one line: ");
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                for(int k=0;k<2;k++){
                    System.out.print(arr[i][j][k]+" ");
                }
            }
        }
        System.out.println();
        System.out.println("block by block: ");
        //traverse array and print block by block(section)
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                for(int k=0;k<2;k++){
                    System.out.print(arr[i][j][k]+" ");
                }
            }
            System.out.println();

        }
        
        System.out.println("row by row: ");
        //traverse array and print row by row
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                for(int k=0;k<2;k++){
                    System.out.print(arr[i][j][k]+" ");
                }
                System.out.println();
            }
        }

    }
}
