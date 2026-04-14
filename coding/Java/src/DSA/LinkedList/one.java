package DSA.LinkedList;


public class one {
    public static void main(String[] args) {

        LinList list = new LinList();

        list.insertFirst(12);
        list.insertFirst(11);
        list.insertLast(10);
        list.insertFirst(13);
        list.insertFirst(15);
        list.insertPos(111, 3);

        list.display();

        list.deletePos(2);

        list.display();

        list.flush();

        list.insertFirst(12);
        list.display();

    }
}
