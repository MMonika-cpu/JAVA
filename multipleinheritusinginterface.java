interface father{
    void fatherdetails(String color);
}
interface mother extends father{
    void motherdetails(float height);
}
class son implements mother{
    public void fatherdetails(String color){
        System.out.println(color);
    }
    public void motherdetails(float height){
        System.out.println(height);
    }
}
public class multipleinheritusinginterface {
    public static void main(String[]args){
        son sc=new son();
        sc.fatherdetails("white");
        sc.motherdetails(5.3f);
    }
}
