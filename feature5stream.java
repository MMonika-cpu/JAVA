import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class feature5stream {
    public static void main(String[] args) {
        List<Integer> l= Arrays.asList(1,5,6,7,9);
        Stream<Integer> s1=l.stream();
        s1.forEach(System.out::println);
    }
}
