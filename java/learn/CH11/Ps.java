package CH11;
abstract class Pen {
    abstract void write();
    abstract void refill();
}
class FountainPen extends Pen{
    public void write(){
        System.out.println("Writing ...");
    }
    public void refill(){
        System.out.println("Refilling");
    }
    void changeNib(){
        System.out.println("Changing nib...");
    }
}
class Monkey{
    void jump(){
        System.out.println("Jumping..");
    }
    void bite(){
        System.out.println("Biting...");
    }
}
interface BasicAnimal{
    void eat();
    void sleep();
}
class Human extends Monkey implements BasicAnimal
{
    @Override
    public void eat() {
        System.out.println("Eating..");
    }
    public void sleep(){
    System.out.println("Sleeping..");
}
    void speak(){
        System.out.println("Hello");
    }
}
abstract class Telephone{
    abstract void ring();
    abstract void lift();
    abstract void disconnect();
        }
class SmartTelephone extends Telephone{
    public void ring(){
        System.out.println("Ringing...");
    }
    public void lift(){
        System.out.println("Picked Up Call...");
    }
    public void disconnect(){
        System.out.println("Disconnected...");
    }
    void heartRate(){
        System.out.println("Heart beating at 78 bpm");
    }

}
interface TvRemote{
    void on();
    void off();
    void changeChannel();
}
interface SmartTvREmote extends TvRemote{
    void wifi();
    void youtube();
}
class Tv implements SmartTvREmote{
    public void wifi(){
        System.out.println("Wifi Connected");
    }
    public void youtube(){
        System.out.println("Youtube...");
    }
    public void on(){
        System.out.println("On..");
    }
    public void off(){
        System.out.println("Off..");
    }
    public void changeChannel(){
        System.out.println("Channel Changed..");
    }
}
public class Ps
{
    public static void main(String[] args)
    {
        FountainPen f=new FountainPen();
        SmartTelephone st=new SmartTelephone();
        Telephone t=new SmartTelephone();
        st.disconnect();
        t.disconnect();
        t.ring();
        st.ring();
        t.lift();

//        t.heartRate(); INVALID as heart rate not accessible in telephone
        st.heartRate();
        Monkey m=new Human();
        BasicAnimal ba=new Human() ;
        Human h=new Human();
        m.jump();
        h.speak();
        ba.sleep();
        f.write();
        f.changeNib();
        f.refill();
        h.bite();
        m.bite();
        ba.eat();
        TvRemote tr=new Tv();
        SmartTvREmote str=new Tv();
        Tv tv=new Tv();
        tr.on();
        str.youtube();
        tr.changeChannel();
        tv.off();
        tv.wifi();
        //ba.jump();Invalid
     }
}

