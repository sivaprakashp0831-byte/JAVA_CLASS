import java.util.*;

public class spsGame {
    static String user_input(){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your choice: ");
        String user = input.nextLine();
        return user.toLowerCase();
    }
    static void check(String user_choice,String computer,int user_count,int computer_count ){
        if(user_choice=="stone" && computer=="scissor"){
            System.out.println("user get 1 point.");
            user_count++;
        }
        else if(user_choice=="paper" && computer=="stone"){
            System.out.println("user get one point");
            user_count++;
        }
        else if(user_choice=="scissor" && computer=="paper"){
            System.out.println("user get one point");
            user_count++;
        }
        else if(user_choice=="scissor" && computer=="stone"){
            System.out.println("computer get one point");
            computer_count++;
        }
        else if(user_choice=="paper" && computer=="scissor"){
            System.out.println("computer get one point");
            computer_count++;
        }
        else if(user_choice=="stone" && computer=="paper"){
            System.out.println("computer get one point");
            computer_count++;
        }
        else if(user_choice=="stone" && computer=="stone"){
            System.out.println("draw.");
        }
        else if(user_choice=="scissor" && computer=="scissor"){
            System.out.println("draw.");
        }
        else if(user_choice=="paper" && computer=="paper"){
            System.out.println("draw.");
        }
    }
     public static void main (String[] args){
        Random r = new Random();
        String[] choice ={"stone","paper","scissor"};
        int user_count=0;
        int computer_count=0;
    
        String computer = choice[r.nextInt(choice.length)];
        String user_choice=user_input();
        System.out.println("computer choice: "+computer);
        check(user_choice,computer,user_count,computer_count);
        
        if(user_count>computer_count){
            System.out.println("-----Winner: user----");
        }
        else if(user_count<computer_count){
            System.out.println("------Winter: computer------");
        }
        else{
            System.out.println("-----Each have equal value: Draw-----");
        }
        
    }
}
