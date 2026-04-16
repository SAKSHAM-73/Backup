package DSA.LinkedList;

public class CirLinList {
    private class Node{
        int val;
        Node next;

        public Node(int val) {
            this.val = val;
        }
    }

    private Node head;
    private Node tail;

    public void insertFirst(int val){

        Node node = new Node(val);

        if(head == null){
            head = node;
            tail = node;
            node.next = node;
            return;
        }

        tail.next = node;
        node.next = head;
        head = node;
    }

}
