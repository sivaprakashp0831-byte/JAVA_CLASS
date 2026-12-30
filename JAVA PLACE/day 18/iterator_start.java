import java.util.*;

public class iterator_start {
    public static void main(String[] args) {
        ArrayList<String> stu = new ArrayList<>();
        stu.add("siva");
        stu.add("prakash");
        stu.add("kavin");
        stu.add("raj");
        Iterator<String> it= stu.iterator();        //not seperate storage , only access and modify 
        while(it.hasNext()){                        //run until last element
            String name=it.next();
            if(name.equals("kavin")){
                it.remove();
            }
        }
        System.out.print("Updated student List: ");
        System.out.println(stu);
    }
}
