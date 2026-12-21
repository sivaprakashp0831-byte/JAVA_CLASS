public class sameName {
    String name;
    int age;
    sameName(String name,int age){
        this.name=name;
        this.age=age;
    }
    void display(){
        System.out.println("Student name: "+name);
        System.out.println("Student age: "+age);
    }
    public static void main(String[] args){
        sameName s1 = new sameName("abc",17);
        sameName s2 = new sameName("cba",18);

        s1.display();
        s2.display();
    }
}
