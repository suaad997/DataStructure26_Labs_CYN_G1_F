package SinglyLinkedList;

public class Main {
    public static void main(String[] args) {
    SinglyLinkedList<String> list=new SinglyLinkedList<String>();

        list.addFirst("Hamas");
        list.addFirst("Mariam");
        list.addFirst("Rahaf");

        list.removeFirst();
        list.display();




    }

}
