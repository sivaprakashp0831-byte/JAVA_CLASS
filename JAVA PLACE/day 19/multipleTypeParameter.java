public class multipleTypeParameter {
    public static <t,u,e> void display(t v1,u v2,e v3){
        System.out.println("Display==> Name: "+v1+" rollNo: "+v2+" Mark: "+v3);
    }
    public static void main(String[] args) {
        display("siva",101,100);
        display("nova",102,100);
        display("jeevan",103,100);
    }
}
