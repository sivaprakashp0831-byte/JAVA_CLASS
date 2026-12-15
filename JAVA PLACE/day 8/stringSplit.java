public class stringSplit {
    public static void main(String[] args) {
        String str = "python,c++,java,html,r";
        String arr[] = str.split(",");
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]+" programming.");
        }
    }
}
