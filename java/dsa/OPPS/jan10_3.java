package DSA.OPPS;

public class jan10_3 {
    //Singleton class
    //Make constructor private
//    Singleton sc=new Singleton();INVALID AS CONST PRIVATE
    Singleton sc1=Singleton.getInstance();
    Singleton sc2=Singleton.getInstance();
    Singleton sc3=Singleton.getInstance();
//    All three refers to same object/instance
}
class Singleton{
    private Singleton(){

    }
    private static Singleton instance;

    public static Singleton getInstance() {
        if(instance==null){
            Singleton obj=new Singleton();
            instance=obj;
        }
    return instance;

    }
}
