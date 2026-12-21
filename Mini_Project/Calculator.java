import java.util.Scanner;
class Calculator {
    static double sum(double n1, double n2) {
        return n1 + n2;
    }

    static double sub(double n1, double n2) {
        return n1 - n2;
    }

    static double mul(double n1, double n2) {
        return n1 * n2;
    }

    static double div(double n1, double n2) {
        return n1 / n2;
    }

    static double mod(double n1, double n2) {
        return n1 % n2;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double n1 = input.nextDouble();
        double n2 = input.nextDouble();

        System.out.println("--Enter Choice--");
        System.out.println("1. Sum");
        System.out.println("2. Sub");
        System.out.println("3. Mul");
        System.out.println("4. div");
        System.out.println("5. Mod");
        System.out.println("Enter (1/2/3/4/5):");

        int choice = input.nextInt();

        switch (choice) {
            case 1:
                System.out.println(sum(n1, n2));
                break;
            case 2:
                System.out.println(sub(n1, n2));
                break;
            case 3:
                System.out.println(mul(n1, n2));
                break;
            case 4:
                System.out.println(div(n1, n2));
                break;
            case 5:
                System.out.println(mod(n1, n2));
                break;
            default:
                System.out.println("Invalid");
        }
    }
}
