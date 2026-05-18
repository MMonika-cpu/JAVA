import java.util.ArrayList;
import java.util.List;

public class list1 {
    public static void main(String[] args) {
        List<Integer> l = new ArrayList<>();
        l.add(10);
        l.add(20);
        l.add(2, 30);
        System.out.println(l);
        l.addFirst(0);
        System.out.println(l);
        l.addLast(40);
        System.out.println(l);
        l.remove(0);

    }
}
