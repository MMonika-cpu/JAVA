class ab1
{
    private String name="apple";
    private int pricess=200;
    public String getpname()
    {
        return name;
    }
    public int getpricess()
    {
        return pricess;
    }
    public void setname(String S)
    {
        this.name=S;
    }

    public void setpricess(int g)
    {
        this.pricess=g;
    }
}

public class encapsultion1 {
    public static void main(String[] args) {
        ab1 obj=new ab1();
        System.out.println(obj.getpname());
        System.out.println( obj.getpricess());
        obj.setname("kashmir apple");
        obj.setpricess(250);
        System.out.println(obj.getpname());
        System.out.println( obj.getpricess());

    }
}