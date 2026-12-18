public class parameterConst {
    String name;
    int age;
    parameterConst(String n,int a){
        name=n;
        age=a;
    }
    void display(){
        System.out.println("Student name: "+name);
        System.out.println("Student age: "+age);
    }
    public static void main(String[] args){
        parameterConst s1 = new parameterConst("abc",17);
        parameterConst s2 = new parameterConst("cba",18);

        s1.display();
        s2.display();
    }
}
