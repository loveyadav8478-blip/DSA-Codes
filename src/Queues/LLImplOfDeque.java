package Queues;

public class LLImplOfDeque {
    Node tail = null;
    Node head = null;
    int size = 0;
    static public class Node{
        int val;
        Node prev = null;
        Node next = null;
        Node(int val){
            this.val = val;
        }
    }
    void addFirst(int v){
        Node nNode = new Node(v);
        if(isEmpty()){
            head = tail = nNode;
        }
        else{
            nNode.next = head;
            head.prev = nNode;
            head = nNode;
        }
        size++;
    }
    void addLast(int v){
        Node nNode = new Node(v);
        if(isEmpty()){
            head = tail = nNode;
        }
        else{
            tail.next = nNode;
            nNode.prev = tail;
            tail = nNode;
        }
        size++;
    }
    int removeFirst(){
        if(isEmpty()){
            System.out.println("Deque is Empty!!");
            return -1;
        }
        int e = head.val;
        if(size==1) head = tail = null;
        else head = head.next;
        size--;
        return e;
    }
    int removeLast(){
        if(isEmpty()){
            System.out.println("Deque is Empty!!");
            return -1;
        }
        int e = tail.val;
        if(size==1) head = tail = null;
        else tail = tail.prev;
        size--;
        return e;
    }
    int getFront(){
        if(isEmpty()) return -1;
        return head.val;
    }
    int getLast(){
        if (isEmpty()) return -1;
        return tail.val;
    }
    boolean isEmpty(){
        return size==0;
    }

    public static void main(String[] args) {
        Node head = new Node(10);

    }
}
