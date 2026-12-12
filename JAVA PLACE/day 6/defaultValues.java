import java.util.Arrays;

public class defaultValues {
    public static void main(String[] args) {
        int intnum[] = new int[3];
        float flonum[] = new float[5];
        double dobnum[] = new double[5];
        long[] longnum = new long[5];
        String[] str = new String[5];
        boolean[] bool = new boolean[5];
        System.out.println("whole array of int: "+Arrays.toString(intnum));
        System.out.println("whole array of float: "+Arrays.toString(flonum));
        System.out.println("whole array of double: "+Arrays.toString(dobnum));
        System.out.println("whole array of long: "+Arrays.toString(longnum));
        System.out.println("whole array of String: "+Arrays.toString(str));
        System.out.println("whole array of boolean: "+Arrays.toString(bool));
    }
}
