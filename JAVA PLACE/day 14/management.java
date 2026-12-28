class employee{
    void calculateBonus(double salary){
        System.out.println("Employee bonus");
    }
}
class manager extends employee{
    @Override
    void calculateBonus(double salary){
        super.calculateBonus(salary);
        double bonus = salary*15/100;
        System.out.println("Salary: "+salary);
        System.out.println("Manager bonus: "+bonus);
        System.out.println("Total: "+(salary+bonus));
    }
}
public class management {
    public static void main(String[] args) {
        manager m = new manager();
        m.calculateBonus(199890);
    }
}
