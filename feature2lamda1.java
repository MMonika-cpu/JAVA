interface i1
{
    void demo();
}



public class feature2lamda1 {
    public static void main(String[] args) {
        i1 obj=() -> System.out.println("developers");//before lamda parameter after lamda is expression

        obj.demo();

    }
}
