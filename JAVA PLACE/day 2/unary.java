public class unary{
    public static void main(String[] args){
        int number=10;
        System.out.println(+number);
        System.out.println(-number);
        System.out.println("print after modify");
        number++;
        System.out.println("post++ "+number);
        ++number;
        System.out.println("pre++ "+number);
        number--;
        System.out.println("post-- "+number);
        --number;
        System.out.println("pre-- "+number);
        System.out.println("now number=10");
        number=10;
        System.out.println(number);
        System.out.println("pre and post "+(++number)+" "+number++);
        System.out.println("pre and post "+(--number)+" "+number--);
        System.out.println("at print, now number=10");
        number=10;
        System.out.println("post++ "+number++);
        System.out.println("after above "+number);
        System.out.println("post-- "+number--);

        
    }
}