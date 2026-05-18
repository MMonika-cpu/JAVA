interface i
{
    default void java()
    {
        System.out.println("demo");
    }
    static  void python()
    {
        System.out.println("python");
    }
}
class j implements i
{

}

public class feature1 {
    public static void main(String[] args) {
        j i1=new j();
        i1.java();
        i.python();


    }
}
