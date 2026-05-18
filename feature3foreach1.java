import java.util.Arrays;
import java.util.List;

public class feature3foreach1 {
    public static void main(String[] args) {
        List<Integer> l= Arrays.asList(1,4,6,5,4);
        l.forEach(i -> System.out.println(i));
        //for(int i=0;i<5;i++)
        //{
          //  System.out.println(l.get(i));
        //}
        //for(int i: l)
        //{
         //   System.out.println(i);
        //}
    }
}
