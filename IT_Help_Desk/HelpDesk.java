public class HelpDesk {

    static Queue q = new Queue();
    static Stack s = new Stack();

    static void resolve() {
        if (q.isEmpty()) {
            System.out.println("No tickets to resolve.");
            return;
        }
        int tickets = q.dequeue();
        s.push(tickets);
        if (s.isEmpty()){
            System.out.println("No tickets to be resolved.");
        }
        System.out.println("Resolved ticket: " + tickets);
    }

    public static void main(String[] args) {

        // Adding Tickets
        q.enqueue(201);
        q.enqueue(202);
        q.enqueue(203);
        q.enqueue(204);
        q.enqueue(205);

        // Displaying Tickets
        System.out.println("Tickets Arrived:-");
        q.display();

        // Opening Tickets
        System.out.println("\nOpen tickets: " + q.size());

        // Searching Tickets
        q.search(204);
        q.search(207);

        // Resolving Tickets
        resolve();
        resolve();
        resolve();

        // Displaying Queue and Stack
        System.out.println("Queue:-");
        q.display();
        System.out.println("\nStack:-");
        s.display();

        // Printing Last resolved Ticket
        System.out.println("\nLast resolved: " + s.peek());

        // Reopening Tickets
        System.out.println("Reopened ticket: " + s.pop());

        // Adding new Ticket
        q.enqueue(206);

        // Displaying Queue 
        q.display();

        // printing 206 in binary
        System.out.println("\nTicket 206 in binary: " + Integer.toBinaryString(206));

        // Resolving Tickets
        resolve();
        resolve();
        resolve();
        resolve();

        // Displaying Stack
        System.out.println("Stack:-");
        s.display();

        // Total Tickets Resolved
        System.out.println("\nResolved Today: " + s.size());
    }
}
