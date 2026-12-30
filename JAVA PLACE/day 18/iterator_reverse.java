import java.util.*;
public class iterator_reverse {
    
    public static void main(String[] args) {
        ArrayList<String> sub = new ArrayList<>();
        sub.add("maths");
        sub.add("english");
        sub.add("tamil");
        sub.add("physics");
        sub.add("chemistry");
        ListIterator<String> it= sub.listIterator();        //not seperate storage , only access and modify 
        while(it.hasNext()){                        //run until last element
            String name=it.next();
            System.out.println(name);
        }
        System.out.println(sub);
        System.out.println("Reverse order: ");
          //listIterator for backward
        ArrayList<String> temp=new ArrayList<>();
        while(it.hasPrevious()){                                             //run until last element
            String name=it.previous();
            System.out.println(name);
            temp.add(name);
        }
        System.out.println(temp);
    }

}



