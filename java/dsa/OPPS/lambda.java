package DSA.OPPS;

import java.util.Arrays;

class Student
{
    int roll;
    int age;

    public Student(int age, int roll) {
        this.age = age;
        this.roll = roll;
    }

    @Override
    public String toString() {
        return  roll +
                " & " + age ;
    }
}
public class lambda{
    public static void main(String[] args){
        Student aryan=new Student(23,1);
        Student ankit=new Student(13,2);
        Student sid=new Student(14,3);

        Student thakur=new Student(33,7);
        Student tiwari=new Student(17,5);
        Student[] list={aryan,ankit,sid,thakur,tiwari};
        System.out.println(Arrays.toString(list));
        Arrays.sort( list, ((o1, o2) -> (int)(o1.age - o2.age)) );
        System.out.println(Arrays.toString(list));
        Arrays.sort( list, ((o1, o2) -> (int)(o1.roll- o2.roll)) );
        System.out.println(Arrays.toString(list));


    }
}
