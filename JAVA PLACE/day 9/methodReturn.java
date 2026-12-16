import java.util.Scanner;
public class methodReturn {            //1.
    static int add(int a,int b){ 
        return a+b;                     //3   //5         //directly printed //return will send to called function
    }
    public static void main(String[] args){

        System.out.println(add(10,20));         //2.   3 return
        System.out.println(add(40,50));         //4.   5 return
    }
}
