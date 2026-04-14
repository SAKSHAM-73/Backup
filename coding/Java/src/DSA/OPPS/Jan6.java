package DSA.OPPS;
class Help{
    int a;
    Help(int a)
    {
        this.a=a;
        System.out.println("Help "+a);
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println(a+" is dying!!");
    }
}

public class Jan6 {
    public static void main(String[] args) {
        Help obj=new Help(10);
        obj=new Help(20);
        obj=new Help(30);
        System.gc();

    }
}
