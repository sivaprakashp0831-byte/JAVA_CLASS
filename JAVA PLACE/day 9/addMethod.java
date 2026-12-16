public class addMethod {
    static void add(int a,int b){
        int sum=a+b; 
        System.out.println("sum: "+sum);      //directly printed //return will send to called function
    }
    public static void main(String[] args){
        add(10,20);
        add(40,50);
    }
}
