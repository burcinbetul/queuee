public class Queue {
    Node front;
    Node rear;
    int size;

    public Queue(){
        size = 0;
        front = null;
        rear = null;
    }
    public void enqueue(int data){
        Node newNode = new Node(data);
        if(isEmpty()){
            front = rear = newNode;
        }
        else{
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }
    public int dequeue(){
        Node deleted = front;
        if(isEmpty()){
            System.out.println("The queue is empty. there no element to delete.");
        }
        else{
            front = front.next;
        }
        size--;
        return deleted.data;
    }
    public void print(){
        Node temp = front;
        System.out.print("front -> ");
        while (temp != null){
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("rear");
    }

    public boolean isEmpty(){
        return size == 0;
    }
    public int size(){
        return size;
    }

}
