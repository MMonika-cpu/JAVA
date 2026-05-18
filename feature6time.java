import java.time.LocalTime;
import java.time.ZoneId;

public class feature6time {
    public static void main(String[] args) {
        LocalTime t=LocalTime.now();//print present time
        LocalTime t1=LocalTime.of(5,45,13);//prints particular time
        LocalTime t2=LocalTime.now(ZoneId.of("Europe/London"));//print particular coutry present time
        System.out.println(t2);
        for(String i : ZoneId.getAvailableZoneIds())
        {
            System.out.println(i);
        }
        System.out.println(t);
        System.out.println(t1);


    }
}
