interface student{
    void study();
}
interface employee{
    void work();
}
class person implements student,employee{
    public void study(){
        System.out.println("student studying in shcool.");
    }
    public void work(){
        System.out.println("employee working 9 to 5 in office.");
    }
}
public class empStuInterface {
    public static void main(String[] args) {
        person p1 = new person();
        person p2 = new person();
        System.out.println("---ABOUT STUDENT---");
        p1.study();
        System.out.println();
        System.out.println("---ABOUT EMPLOYEE---");
        p2.work();
    }
}
