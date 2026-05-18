class outer{
    class inner //without private keyword
    {
        void demo()
        {
            System.out.println("inner class");
        }
    }
}
public class innerclass {
    public static void main(String[]args){
        outer o=new outer();
        outer.inner i=o.new inner();
        i.demo();
    }

}
