class a{
    void demo() {
        class b {
            void ruchi() {
                System.out.println("method local inner class");
            }
        }
        b sc=new b();
        sc.ruchi();
    }
}
public class methodlocal {
    public static void main(String[]args){
        a obj=new a();
        obj.demo();
    }
}
