package DSA.OPPS;
class Parent{
    int a;
    Parent(int a){
        this.a=a;
    }
}
class Child extends Parent{
    int b;
    Child(int b){
        super(b+5);
        this.b=b;
    }
}
class sibling extends Parent{
    int c;
    sibling(int c){
        super(c+3);
        this.c=c;
    }
}
class Grandchild extends Child {
    int d;
    Grandchild(int d){
        super(d+13);
        this.d=d;
    }
}
public class jan11_2 {
    public static void main(String[] args) {
        Grandchild first=new Grandchild(1);
        System.out.println(first.a);
        System.out.println(first.b);
        System.out.println(first.d);
    }
}
