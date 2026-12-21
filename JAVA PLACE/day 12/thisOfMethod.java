public class thisOfMethod {
    String name="abc";        //one default input
    void display(){
        System.out.println(name);
    }
    void show(thisOfMethod s){
        s.display();
    }
    void callDisplay(){
        //passing current object
        show(this);
    }
    public static void main(String[] args) {
        thisOfMethod s1 = new thisOfMethod();
        s1.name="abc";                //input with object
        s1.callDisplay();
    }
}
