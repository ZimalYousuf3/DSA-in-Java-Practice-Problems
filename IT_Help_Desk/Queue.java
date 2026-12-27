public class Queue {
    Node rear;
    Node front;

    Queue(){
        this.front = null;
        this.rear = null;
    }

    void enqueue(int data) {
        Node newNode = new Node(data);

        if (isEmpty()) {
            front = rear = newNode;
        }
        else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue underflow!");
            return -1;
        }
        
        Node temp = front;
        front = front.next;
        int value = temp.data;
        temp = null;
        return value;
    }

    int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return -1;
        }
        return front.data;
    }

    boolean isEmpty() {
        return (front == null);
    }

    int size() {
        int count = 0;
        Node temp = front;

        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    void display() {
        Node temp = front;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    void search(int value) {
        Node temp = front;

        while (temp != null) {
            if (temp.data == value) {
                System.out.println(value + " is waiting");
                return;
            }
            temp = temp.next;
        }
        System.out.println(value + " is not waiting");
    }
}