interface A1{
    abstract void demo();//in interface if we dont give keyword abstract it itself take by default
    abstract  void java();
}
class B1 implements A1{
    public void demo(){
        System.out.println("hello demo");
    }
    public void java(){
        System.out.println("hello java");
    }
}
public class interface1 {
    public static void main(String[]args) {
        A1 sc = new B1();
        sc.demo();
        sc.java();
    }
}
