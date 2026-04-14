package DSA.LinkedList;

public class LinList {

    private class Node{

        private int value;
        private Node next;

        public Node(int value) {
            this.value = value;
        }

        public Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }

    }

    private Node head;
    private Node tail;
    private int size;

    public LinList() {
        this.size = 0;
    }

    public void insertFirst(int val){
        Node node = new Node(val);
        node.next = head;
        head = node;

        if(tail == null){   //this is to find if list originally empty
            tail = head;
        }
        size += 1;
    }

    public void insertPos(int val, int index){
        if(index == 0){
            insertFirst(val);
            return;
        }
        if(index == size){
            insertLast(val);
            return;
        }
        Node ptr = head;
        for (int i = 0; i < index-1; i++) {
            ptr = ptr.next;
        }
        Node node = new Node(val, ptr.next);
        ptr.next = node;
        size += 1;
    }

    public void insertLast(int val){
        Node node = new Node(val);
        if(tail == null){
            insertFirst(val);
            return;
        }
        tail.next = node;
        tail = node;
        size += 1;
    }

    public void deleteFirst(){
        head = head.next;
        if(head == null){
            tail = null;
        }
        size -= 1;
    }

    public void deletePos(int index){
        if(index == 0){
            deleteFirst();
            return;
        }
        if(index == size){
            deleteLast();
            return;
        }
        Node ptr = head;
        for (int i = 0; i < index-1; i++) {
            ptr = ptr.next;
        }
        ptr.next = ptr.next.next;
        size -= 1;
    }

    public void deleteLast(){
        if (size <= 1) {
            deleteFirst();
            return;
        }
        Node ptr = head;
        while(ptr.next != tail)
            ptr = ptr.next;
        ptr.next = null;
        tail = ptr;
        size -= 1;
    }

//    public Node get(int index){
//        Node node = head;
//        for (int i = 0; i < index; i++) {
//            if(node != null)    node = node.next;
//        }
//        return node;
//    }

//    public Node find(int val){
//        Node node = head;
//        while(node != null){
//            if(node.value == val){
//                return node;
//            }
//            node = node.next;
//        }
//        return null;
//    }

    public void flush(){
        head = null;
        tail = null;
        size = 0;
    }

    public void display(){
        Node ptr = head;
        while(ptr != null){
            System.out.print(ptr.value+" -> ");
            ptr = ptr.next;
        }
        System.out.println("NULL");
    }


}
