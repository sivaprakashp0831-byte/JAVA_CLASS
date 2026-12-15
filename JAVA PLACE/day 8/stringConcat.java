public class stringConcat {
    public static void main(String[] args) {
        String n1 = "10";                    //literal
        String n2 ="20";
        String m1 = "java";
        String m2 = "welcome to ";
        System.out.println(m2.concat(m1));
        System.out.println(m2+m1);
        System.out.println(n1+n2);                     //str+str
        int n3 =20;
        System.out.println(n1+n3);                     //str+int
        int n4 = 20;
        System.out.println(n3+n4);                     //int+int
        //for concat
        n1.concat(n2);                                  //not stored
        System.out.println(n1);                         //original
        n1=n1.concat(n2);                                  //not stored
        System.out.println(n1);  
        System.out.println(n1.concat(n2));           //stored printed directly
        //System.out.println(n1.concat(n3));-------error because of int n3
        //System.out.println(n3.concat(n4));-------error because of both are integer
    }
}
