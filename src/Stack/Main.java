package Stack;

public class Main
{
    public static void main(String[] args) {
        LinkedStack<Integer> lstack =new LinkedStack<Integer>();
        lstack.push(11);
        lstack.push(22);
        lstack.push(33);
        lstack.push(44);
        lstack.push(55);
        lstack.pop();
        lstack.pop();
        System.out.println("the top is: "+lstack.top());
        System.out.println("----------------display---------------");
        lstack.display();
    }
}
