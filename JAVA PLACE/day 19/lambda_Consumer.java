import java.util.function.Consumer;    //used funcion in lambda
public class lambda_Consumer {
    public static void main(String[] args) { 
        Consumer<String> d=name->{                         //functionName<dataType> funVariable=var->{
            System.out.println("Name: "+name);             //Statement;
        };                                                 //};
        d.accept("siva");                                  //funVariable.accept(value);         accept pass value to function
    }
}
