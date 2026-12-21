import java.util.Random;
import java.util.Scanner;
public class rps{
    static String getcomputer(){
        Random r=new Random();
        String[] choices={"Rock","Paper","Scissor"};
        String computerchoice=choices[r.nextInt(choices.length)];
        return computerchoice;
    }
    static void displaychoice(){
        System.out.println("choice:");
        System.out.println("1 .Rock");
        System.out.println("2 .Paper");
        System.out.println("1 .scissor");
    }
    static void checkwinner(String com, String usr){
        com=com.toLowerCase();
        usr=usr.toLowerCase();
        if(usr.equals(com)){
            System.out.println("Draw");
           
        }
        else if(usr.equals("rock")&&com.equals("scissor")||(usr.equals("scissor")&& com.equals("paper"))||usr.equals("paper")&& com.equals("rock")){
            System.out.println("You Won The Game.");

        }
        else{
            System.out.println("You Loss the Game.");
        }
    }
    static void startgame(){
        Scanner sc=new Scanner(System.in);
        String user;
        displaychoice();
        System.out.print("Enter your choice: ");
        user=sc.next();
        String compch=getcomputer();
        System.out.println("Compuert Choices: "+compch);
        checkwinner(compch, user);
        sc.close();
    }
    public static void main(String[] args) {
        System.out.println("-----Rock Paper Scissor Game----");
        startgame();
    }
}
