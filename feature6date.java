import java.time.LocalDate;

public class feature6date {
    public static void main(String[] args) {
        LocalDate d= LocalDate.now();//now is used to provide presnt data
        LocalDate e= LocalDate.of(2005,07,10);//of method for fetching any particular date
        System.out.println(d);
        System.out.println(e);
    }
}
