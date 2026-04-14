package CH12.Ps.Question2.folder.folder_l1.folder_2;
import CH12.Ps.Question1.*;
class Question4 extends Calculator{
    void call(){
        System.out.println(a);
        //System.out.println(b);-->shows error
    }
}
public class Level {
    public static void main(String[] args) {
        System.out.println("This is multi levelled package");
        // a=10 value in calculator class but protected
        //b=5 value default
        Question4 obj=new Question4();
        obj.call();;




    }
}
