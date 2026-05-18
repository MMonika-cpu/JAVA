import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class feature4functionalinterface {
    public static void main(String[] args) {
        List<Integer> l= Arrays.asList(1,5,7,9,10);
        Consumer<Integer> obj= ( i)-> System.out.println(i);


        l.forEach(i-> System.out.println(i));
    }
}
