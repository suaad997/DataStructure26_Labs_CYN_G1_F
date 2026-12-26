package DoublyLinkedList;

public class Main {
    public static void main(String[] args) {
        DoublyLinkedList<Integer> dlsit=new DoublyLinkedList<Integer>();
        dlsit.addFirst(1);
        dlsit.addFirst(5);
        dlsit.addFirst(6);
        dlsit.addLast(8);
        dlsit.addLast(2);  //       5 1 8
        dlsit.removeFirst();
        dlsit.removeLast();
        System.out.println(dlsit.getFirst()); // 5
        System.out.println(dlsit.getLast());// 8
        dlsit.display();// null<--header<-->5<-->1<-->8<-->trailer-->null


    }
}
