package Stack;

public class Main {
    public static void main(String[] args) {
        LinkedStack<Integer> lstack=new LinkedStack<Integer>();
        lstack.push(1);
        lstack.push(2);
        lstack.push(3);
        System.out.println("the top is:"+lstack.top());
        lstack.pop();
        lstack.display();
    }
}
