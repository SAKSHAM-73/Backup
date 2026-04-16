package DSA.OPPS;

public class jan14 {
    int num;

    public jan14(int num) {
        this.num = num;
    }
// gives unique number representation of object
    // used to check if object is same or not
    @Override
    public int hashCode() {
        return super.hashCode();//default implementaion in object class
//        return num;
    }
//default implementation checks if two objects share same memory location ,same as ==
    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
//   // Self implementation checks  if objects holds same value
//    @Override
//    public boolean equals(Object obj) {
//        return this.num==((jan14)obj).num;//type casted obj to jan14 type from Object type
//    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
//
    @Override
    public String toString() {
        return super.toString();
    }
//Runs when garbage collector hits
    @Override
    protected void finalize() throws Throwable {
        super.finalize();
    }

    public static void main(String[] args) {
        jan14 obj=new jan14(100);
        jan14 obj2=obj;
        jan14 obj3=new jan14(100);
//        System.out.println(obj.hashCode());//
//        System.out.println(obj2.hashCode());//Both will return same code as referencing the same object
//        System.out.println(obj3.hashCode());
//        if(obj==obj2)//checks if both point to same object in heap memory
//            System.out.println("Same object");
//        if(obj==obj3)//checks if both point to same object in heap memory
//            System.out.println("Same object");
//        else System.out.println("Not same object");
        if (obj.equals(obj3)){
            System.out.println("Similar object");
            //My implementation checks if both hold same num value
            //Default implementation should have checked if both have similar objects
        }
        else System.out.println("Not same value");
    }
}
