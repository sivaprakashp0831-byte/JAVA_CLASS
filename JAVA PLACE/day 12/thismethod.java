public class thismethod {
    int a;
    int b;
    static void add(int a1,int b1){
        int a=a1;
        int b=b1;
        System.out.println("sum: "+(a+b));
    }
    void display(){
        System.out.println("--calling method with this--");
        this.add(10,20);
    }
    public static void main(String[] args) {
        thismethod s1 = new thismethod();
        s1.display();
    }
}
