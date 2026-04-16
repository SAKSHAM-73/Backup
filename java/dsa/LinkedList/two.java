package DSA.LinkedList;

public class two {
    public static void main(String[] args) {
        DoubleLinList list = new DoubleLinList();
        list.insertFirst(12);
        list.insertLast(10);
        list.insertFirst(11);
        list.insertFirst(13);
        list.insertFirst(15);

        list.display();
    }
}
