//package Queues;
//
//public class LLImplOfCDQ {
//    Node tail = null;
//    Node head = null;
//    int size = 0;
//    static public class Node{
//        int val;
//        Node prev = null;
//        Node next = null;
//        Node(int val){
//            this.val = val;
//        }
//    }
//    void addFirst(int v){
//        Node nNode = new Node(v);
//        if(isEmpty()){
//            System.out.println("Circular Deque is Empty");
//            return;
//        }
//        if(size==0){
//            head = tail = nNode;
//        }
//    }
//    void addLast(int v){
//
//    }
//    int removeFirst(){
//
//    }
//    int removeLast(){
//
//    }
//    int getFront(){
//        if(isEmpty()) return -1;
//        return head.val;
//    }
//    int getLast(){
//        if (isEmpty()) return -1;
//        return tail.val;
//    }
//    boolean isEmpty(){
//        return size==0;
//    }
//}
