public class consOverloading {
    String name;
    int age;
    String dept;
    //constructor 1
    consOverloading(){
        name="unknown";
        age=20;
        dept="not assigned";
    }
    //constructor 2
    consOverloading(String n){
        name=n;
        age=20;
        dept="not assigned";
    }
    //constructor 3
    consOverloading(String n,int a){
        name=n;
        age=a;
        dept="cse";
    }
    //constructor 4
    consOverloading(String n,int a,String d){
        name=n;
        age=a;
        dept=d;
    }
    void display(){
        System.out.println("-------------------");
        System.out.println("name: "+name);
        System.out.println("age: "+age);
        System.out.println("dept: "+dept);
    }
    public static void main(String[] args) {
        consOverloading s1=new consOverloading();
        consOverloading s2=new consOverloading("abc");
        consOverloading s3=new consOverloading("abd",18);
        consOverloading s4=new consOverloading("xyz",17,"it");
        s1.display();
        s2.display();
        s3.display();
        s4.display();
    }

}
