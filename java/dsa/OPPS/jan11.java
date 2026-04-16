package DSA.OPPS;
class Species{
    Species(){
        System.out.println("Species constructor");
    }
    void one(){
        System.out.println("One");
    }
    void two(){
        System.out.println("Two");
    }
}
class Human extends Species{
    Human() {
        super();
        System.out.println("Human constructor");
    }

    @Override
    void two() {
        System.out.println("Two Overridden");
    }
    void speak(){
        System.out.println("Hello!!");
    }
}
public class jan11 {
    public static void main(String[] args) {
        Species obj1=new Species();
        Species obj2=new Human();
        Human obj3=new Human();
//        Human obj4=new Species();//Cant be done
        obj1.one();
        obj1.two();
//        obj1.speak();//No access to child
        obj3.speak();
        obj3.one();
        obj3.two();
        obj2.one();
        obj2.two();
//        obj2.speak();// not allowed as ref type species
    }

}
