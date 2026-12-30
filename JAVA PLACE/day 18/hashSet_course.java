import java.util.*;

public class hashSet_course {
    public static void main(String[] args) {
        HashSet<String> courses = new HashSet<>();
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of course: ");
        int n = input.nextInt();
        System.out.println("----Enter "+n+" course----");
        for(int i=0 ;i<n;i++){
            System.out.print("Enter Course "+(i+1)+" : ");
            String course = input.next();
            courses.add(course);
        }
        
        System.out.println("Enter course to check whether it present or not: ");
        String check = input.next();
        if(courses.contains(check)){
            System.out.println("That course available");
        }
        else{
            System.out.println("That course not available");
        }
        System.out.println("All available courses: "+courses);


    }    
}
