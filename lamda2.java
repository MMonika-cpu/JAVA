
    interface i2
    {
        void demo(int i,int j);
    }



    public class lamda2 {
        public static void main(String[] args) {
            i2 obj=(int i,int j) -> System.out.println("developers "+(i+j));
            obj.demo(7,9);

        }
    }

