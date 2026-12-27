public class Stack {
    Node top;

    Stack() {
        this.top = null;
    }

    void push(int data) {
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
    }

    int pop() {
        if (isEmpty()) {
            System.out.println("Stack underflow!");
            return -1;
        }
        
        Node temp = top;
        top = top.next;
        int value = temp.data;
        temp = null;
        return value;
    }

    int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return -1;
        }
        return top.data;
    }

    boolean isEmpty() {
        return (top == null);
    }

    int size() {
        int count = 0;
        Node temp = top;

        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    void display() {
        Node temp = top;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

}