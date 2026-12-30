import java.util.*;
public class numbersStack {
    public static void main(String[] args) {
        Stack<Integer> numbers = new Stack<>();
        Scanner input = new Scanner(System.in);
        System.out.print("Enter how many numbers you need to store in Stack: ");
        int n = input.nextInt();
        for(int i =0; i<n;i++){
            int number = input.nextInt();
            numbers.push(number);
        }
        System.out.println("top element: "+numbers.peek());
        numbers.pop();
        System.out.println(numbers);

        
    }    
}
