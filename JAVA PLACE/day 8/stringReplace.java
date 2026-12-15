public class stringReplace {
    public static void main(String[] args) {
        String str ="java java java";
        String r1= str.replace("java","python");       //convert java==>python
        String r2 = str.replaceFirst("java","python"); //convert only first java==>python
        String r3 = str.replaceAll("java","python");  //convert all java
        System.out.println(r1);
        System.out.println(r2);
        System.out.println(r3);
    }
}
