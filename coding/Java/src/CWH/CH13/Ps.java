package CH13;
class GoodMorning extends Thread
{
    @Override
    public void run()
    {
        while (true)
        {
            try
            {
                Thread.sleep(200);
            }
            catch (Exception e)
            {
                System.out.println(e);
            }
            System.out.println("Good Morning!!");
        }
    }
}
class Welcome extends Thread
{
    @Override
    public void run()
    {
        while(true){

        try
        {
            Thread.sleep(200);
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
            System.out.println("Welcome!!");
        }
    }
}
public class Ps {
    public static void main(String[] args) {
        GoodMorning gm=new GoodMorning();
        Welcome w=new Welcome();
        w.setPriority(2);
        gm.setPriority(9);
        System.out.println(w.getPriority());
        System.out.println(gm.getPriority());
        w.start();
        gm.start();
    }
}

