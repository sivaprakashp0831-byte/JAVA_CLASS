import java.util.*;
public class calculateValid {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        ArrayList<Double> valid = new ArrayList<>();
        System.out.print("Enter a input: ");
        String var = input.nextLine();
        String[] var1 =var.split(" ");
        boolean check = false;
        for(String i:var1){
            try{
                valid.add(Double.parseDouble(i));

            }catch(NumberFormatException e){
                check=true;
            }
        }
        if(valid.isEmpty()){
            System.out.println("there valid numbers to calculate average");
        }
        else{
            double sum=0;
            for (Double i:valid){
                sum=sum+i;
            }
            double avg=sum/valid.size();
            System.out.println("Sum: "+sum);
            System.out.println("Average: "+avg);
        }
    }
}
