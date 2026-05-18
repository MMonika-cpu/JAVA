interface parents{//for multilevel
    void parentdemo(String color);
}
interface childss extends parents{
    void childdemo(float height);
}
class grandchild implements childss{
    public void parentdemo(String color){
        System.out.println(color);
    }
    public void childdemo(float height){
        System.out.println(height);
    }
}
public class interface3withclass {
    public static void main(String[] args) {
        grandchild sc = new grandchild();
        sc.parentdemo("brown");
        sc.childdemo(5.4f);
    }

}

