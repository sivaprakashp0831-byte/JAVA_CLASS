class student{
    void calt(int m1,int m2){
        int total=m1+m2;
        System.out.println("total: "+total);
        calavg(total);
        System.out.println();
    }
    void calavg(int total){
        int avg = total/2;
        System.out.println("average: "+avg);
    }
    void calt(int m1,int m2,int m3){
        int total1=m1+m2+m3;
        System.out.println("total: "+total1);
        calavg3(total1);
        System.out.println();
    }
    void calavg3(int total1){
        int avg = total1/3;
        System.out.println("average: "+avg);
    }
    void calt(double m1,double m2){
        double total=m1+m2;
        System.out.println("total: "+total);
        calavg(total);
        System.out.println();
    }
    
    void calt(int m1,double m2){
        double total=m1+m2;
        calavg(total);
        System.out.println("total:  "+total);
        System.out.println();
    }
    void calavg(double total){
        double avg = total/2;
        System.out.println("average: "+avg);
    }

}
public class marks_student{
    public static void main(String[] args) {
        student m =  new student();
        m.calt(80,90);
        m.calt(80,90,70);
        m.calt(80.5,90.8);
        m.calt(80,90.6);

    }
}
