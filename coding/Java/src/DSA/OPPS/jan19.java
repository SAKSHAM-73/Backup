package DSA.OPPS;
interface Engine {
    final static int price=70000;
    void start();
    void stop();
    void acc();
}
interface Music {
    void start();
    void stop();
}
class CDplayer implements Music{

    @Override
    public void start() {
        System.out.println("Music start");
    }

    @Override
    public void stop() {
        System.out.println("Music stop");

    }
}
class PowerEngine implements Engine{

    @Override
    public void start() {
        System.out.println("Start power engine");
    }

    @Override
    public void stop() {
        System.out.println("Stop power engine");

    }

    @Override
    public void acc() {
        System.out.println("Acc power engine");
    }
}
class ElectricEngine implements Engine{

    @Override
    public void start() {
        System.out.println("Start electric engine");
    }

    @Override
    public void stop() {
        System.out.println("Stop electric engine");

    }

    @Override
    public void acc() {
        System.out.println("Acc electric engine");
    }
}
class NiceCar{
    private Engine engine;
    private Music mp3=new CDplayer();
    public NiceCar(Engine engine) {
        this.engine = engine;
    }
    public NiceCar() {
        this.engine = new PowerEngine();
    }
    public void start(){
        engine.start();
    }
    public void stop(){
        engine.stop();
    }
    public void acc(){
        engine.acc();
    }
    public void startMusic(){
        mp3.start();
    }
    public void stopMusic(){
        mp3.stop();
    }
    public void upgradeEngine(Engine engine){
        this.engine=engine;
    }
}
public class jan19{
    public static void main(String[] args) {
        NiceCar nissan=new NiceCar();
        nissan.startMusic();
        nissan.start();
        nissan.upgradeEngine(new ElectricEngine());
        nissan.start();
    }
}