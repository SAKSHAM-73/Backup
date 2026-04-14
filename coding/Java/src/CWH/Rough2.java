package CWH;

class MyThread11  implements Runnable{
    @Override
    public void run() {
        while(true){
            System.out.println("Happy");}
    }
}class MyThread12  implements Runnable{
    @Override
    public void run() {
        while(true){;
            System.out.println("Sad");}
    }
}class MyThread13 implements Runnable{
    @Override
    public void run() {
        while(true){
            System.out.println("Excited");}
    }
}class MyThread14 implements Runnable{
    @Override
    public void run() {
        while(true){
            System.out.println("Horrified");}
    }
}class MyThread15 implements Runnable{
    @Override
    public void run() {
        while(true){
            System.out.println("Nerveous");}
    }
}class MyThread16 implements Runnable{
    @Override
    public void run() {
        while(true){
            System.out.println("Joyful");}
    }
}class MyThread17 implements Runnable{
    @Override
    public void run() {
        while(true){
            System.out.println("Killing");}
    }
}class MyThread18 implements Runnable{
    @Override
    public void run() {
        while(true){
            System.out.println("Amazed");}
    }
}

public class Rough2
{
    public static void main(String[] args)
    {

        MyThread12 bullet2 =new MyThread12();
        MyThread11 bullet1 = new MyThread11();
        Thread gun1  =new Thread(bullet1);
        Thread gun2 =new Thread(bullet2);
        gun1.setPriority(10);
        gun2.setPriority(Thread.MIN_PRIORITY);
        gun1.start();gun2.start();
    }
}