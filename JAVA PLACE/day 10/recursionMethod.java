public class recursionMethod {
    static void display(int n){                 //method 1 
        if(n==100){                               //base condition
            return;                             //break or stop recursion
        }
        System.out.println(n);                  //recursion or function(method ) call itself
        display(n+1);
    }
    public static void main(String[] args) {
        display(1);                         //start 
    }
}
