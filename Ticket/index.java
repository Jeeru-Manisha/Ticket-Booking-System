/* =========================
   Ticket Counter (Shared Resource)
   ========================= */
class TicketCounter {
    private int availableTickets;

    public TicketCounter(int tickets) {
        this.availableTickets = tickets;
    }

    // Synchronized method to prevent overbooking
    public synchronized void bookTicket(String userName, int ticketsRequested) {
        System.out.println(userName + " is trying to book " + ticketsRequested + " ticket(s)");

        if (ticketsRequested <= availableTickets) {
            System.out.println("Booking successful for " + userName);
            availableTickets -= ticketsRequested;
            System.out.println("Tickets left: " + availableTickets);
        } else {
            System.out.println("Booking failed for " + userName + 
                               " (Not enough tickets available)");
        }
        System.out.println("--------------------------------");
    }
}

/* =========================
   User Thread
   ========================= */
class User extends Thread {
    private TicketCounter counter;
    private String userName;
    private int ticketsRequested;

    public User(TicketCounter counter, String userName, int ticketsRequested) {
        this.counter = counter;
        this.userName = userName;
        this.ticketsRequested = ticketsRequested;
    }

    @Override
    public void run() {
        counter.bookTicket(userName, ticketsRequested);
    }
}

/* =========================
   Main Class
   ========================= */
public class TicketBookingSystem {
    public static void main(String[] args) {

        // Limited tickets
        TicketCounter counter = new TicketCounter(10);

        // Multiple users (threads)
        User u1 = new User(counter, "User-1", 4);
        User u2 = new User(counter, "User-2", 3);
        User u3 = new User(counter, "User-3", 5);
        User u4 = new User(counter, "User-4", 2);

        // Start threads
        u1.start();
        u2.start();
        u3.start();
        u4.start();
    }
}
