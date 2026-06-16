import java.util.Arrays;

public class Sprint {
    private final int capacity;
    private final int ticketsLimit;
    private final Ticket[] tickets;
    private int ticketCount;

    public Sprint(int capacity, int ticketsLimit) {
        this.capacity = capacity;
        this.ticketsLimit = ticketsLimit;
        this.tickets = new Ticket[ticketsLimit];
        this.ticketCount = 0;
    }

    private boolean canAddTicket(Ticket ticket) {
        if (ticket == null || ticket.isCompleted()) {
            return false;
        }
        if (ticketCount >= ticketsLimit) {
            return false;
        }
        if (getTotalEstimate() + ticket.getEstimate() > capacity) {
            return false;
        }
        return true;
    }

    public boolean addUserStory(UserStory userStory) {
        if (canAddTicket(userStory)) {
            tickets[ticketCount++] = userStory;
            return true;
        }
        return false;
    }

    public boolean addBug(Bug bugReport) {
        if (canAddTicket(bugReport)) {
            tickets[ticketCount++] = bugReport;
            return true;
        }
        return false;
    }

    public Ticket[] getTickets() {
        return Arrays.copyOf(tickets, ticketCount);
    }

    public int getTotalEstimate() {
        int total = 0;
        for (int i = 0; i < ticketCount; i++) {
            total += tickets[i].getEstimate();
        }
        return total;
    }
}