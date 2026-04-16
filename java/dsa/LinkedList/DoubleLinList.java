package DSA.LinkedList;

public class DoubleLinList {
    private class Node{
        int val;
        Node prev;
        Node next;

        public Node(int val) {
            this.val = val;
        }

        public Node(int val, Node prev, Node next) {
            this.val = val;
            this.prev = prev;
            this.next = next;
        }
    }

    private Node head;

    public void insertFirst(int val){
        Node node = new Node(val);
        node.next = head;
        node.prev = null;
        if(head != null)
            head.prev = node;
        head = node;
    }

    public void insertLast(int val){
        Node node = new Node(val);
        if(head == null){
            head = node;
            return;
        }
        Node ptr = head;
        while(ptr.next != null){
            ptr = ptr.next;
        }
        ptr.next = node;
        node.prev = ptr;
    }

    public void delete(){
        Node node = head;
        if(node == null)
            return;
        head = node.next;
        head.prev = null;
    }

    public void deleteLast(){
        Node ptr = head;
        if(ptr == null)
            return;
        if(ptr.next == null){
            head = null;
            return;
        }
        while(ptr.next.next != null){
            ptr = ptr.next;
        }
        ptr.next.prev = null;
        ptr.next = null;
    }

    public void display(){
        Node node = head;
        while(node != null){
            System.out.print(node.val + " -> ");
            node = node.next;
        }
        System.out.println("NULL");
    }

    public void displayReverse(){
        Node node = head;
        Node last = null;
        while(node != null){
            if(node.next == null)
                last = node;
            node = node.next;
        }
        node = last;
        while(node != null){
            System.out.print(node.val + " -> ");
            node = node.prev;
        }
        System.out.println("NULL");
    }
}
