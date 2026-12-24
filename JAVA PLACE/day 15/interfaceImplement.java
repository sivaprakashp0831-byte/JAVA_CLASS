interface gps{
    void navigation();           //automatically abstract while at interface
}
interface musicPlayer{
    void play();                //automatically abstract while at interface
}
class car implements gps,musicPlayer{
    public void navigation(){
        System.out.println("GPS navigation activated");
    }
    public void play(){
        System.out.println("--Music start playing--");
    }
}
public class interfaceImplement {
    public static void main(String[] args) {
        car c = new car();
        c.navigation();
        c.play();
    }
}
