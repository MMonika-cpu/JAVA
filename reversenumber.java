
    import java.util.Scanner;

    public class reversenumber {
        public static void main(String[] args) {
            Scanner rr=new Scanner(System.in);
            System.out.println("Enter the value");
            int n= rr.nextInt();//n=25
            int rev=0;
            while(n!=0)//25!=0
            {
                int m=n%10;//int m=25%10;=5
                rev=rev*10+m;//0*10+5=5
                n=n/10;//2=2/10=2
            }
            System.out.println("reverse is "+rev);
        }
    }

