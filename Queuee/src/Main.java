//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Queue queue = new Queue();
        queue.enqueue(2);
        queue.enqueue(4);
        queue.enqueue(6);
        queue.enqueue(8);
        queue.enqueue(10);
        queue.print();
        System.out.println("Size: " + queue.size());

        System.out.println("Deleting node: " + queue.dequeue());
        System.out.println("Deleting node: " + queue.dequeue());
        System.out.println("Size: " + queue.size());
        queue.print();





    }
}