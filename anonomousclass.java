abstract class b{
    abstract void demo();
}
public class anonomousclass {
    public static void main(String[]args){
        b sc=new b(){
            public void demo(){
                System.out.println("java ");
            }
        };
        sc.demo();

    }
}
