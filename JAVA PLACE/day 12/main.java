class accessPrivate {
    private int mark = 80;
    public void display(int a){
        System.out.println("Student mark: "+mark);
    }
}
public class main{
    public static void main(String[] args) {
        accessPrivate s1 = new accessPrivate();
        s1.display(10);     //even if argument value given it won't change class private variable
        //s1.mark=70; error because mark is private variable 
        
    }
}
