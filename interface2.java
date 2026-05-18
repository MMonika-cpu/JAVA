interface C1{
    default void person1(String name,int age){
        System.out.println(name+" "+age);
    }
    static void dog(String color){
        System.out.println(color);
    }
}
class D1 implements C1{

}

public class interface2 {
    public static void main(String[]args){
        D1 sc=new D1();
        sc.person1("Ruchi",3);
        C1.dog("brown");//for static no need of creating object
    }
}