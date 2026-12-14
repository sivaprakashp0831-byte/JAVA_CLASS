import java.util.Arrays;

public class SimpleArrayOperations {
    public static void main(String[] args) {
        int[] number = {10, 20, 30, 40};

        int[] afterAdd = new int[number.length + 1];
        for (int i = 0; i < number.length; i++) {
            afterAdd[i] = number[i];
        }
        afterAdd[number.length] = 50;
        number = afterAdd;
        System.out.println("After Add: " + Arrays.toString(number));

        int[] afterInsert = new int[number.length + 1];
        for (int i = 0; i < 2; i++) {
            afterInsert[i] = number[i];
        }
        afterInsert[2] = 25;
        for (int i = 2; i < number.length; i++) {
            afterInsert[i + 1] = number[i];
        }
        number = afterInsert;
        System.out.println("After Insert: " + Arrays.toString(number));

        number[3] = 35;
        System.out.println("After Update: " + Arrays.toString(number));

        int[] afterDelete = new int[number.length - 1];
        for (int i = 0, j = 0; i < number.length; i++) {
            if (i != 1) {
                afterDelete[j++] = number[i];
            }
        }
        number = afterDelete;
        System.out.println("After Delete: " + Arrays.toString(number));

        int found = -1;
        for (int i = 0; i < number.length; i++) {
            if (number[i] == 40) {
                found = i;
                break;
            }
        }
        System.out.println("Found 40 at index: " + found);
    }
}
