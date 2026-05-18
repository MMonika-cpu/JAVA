class outer1{
    class inner1{
        private void demo1(){
            System.out.println("inner class");
        }
    }
    void fullstack(){
        inner1 i=new inner1();
        i.demo1();
    }
}
public class innerclass1 {
    public static void main(String[]args){
        outer1 sc=new outer1();
        sc.fullstack();
    }
}
