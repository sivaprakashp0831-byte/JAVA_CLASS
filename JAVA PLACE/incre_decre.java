public class incre_decre{
    public static void main(String[] args){
        int a=10;
        int b=a++;     /*here only 'a' will be assigned not its updated value to 'b' because of post ,
         but that 'a' will updated*/
        System.out.println("a:"+a+","+"b:"+b+" ->b post incre of a"); 
        a=10;
        b=++a;      //here both will be updated due to pre
        System.out.println("a:"+a+","+"b:"+b+" ->b pre incre of a");
        a=10;
        b=a--;      //as same as post increment
        System.out.println("a:"+a+","+"b:"+b+" ->b post decre of a");
        a=10;
        b=--a;     //same as pre increment
        System.out.println("a:"+a+","+"b:"+b+" ->b pre decre of a");

    }
}