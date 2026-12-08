class Engineer {
    private String name;
    private int openTickets;

    public static final int MAX_LOAD = 5;
    public Engineer(String name) {
        setName(name);
        this.openTickets = 0;
    }
    public String getName() {
        return name;
    }
    public int getOpenTickets() {
        return openTickets;
    }
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or blank");
        }
        this.name = name;
    }
    public boolean assign() {
        if (openTickets < MAX_LOAD) {
            openTickets++;
            return true;
        }
        return false;
    }
    public void close() {
        if (openTickets > 0) {
            openTickets--;
        }
    }
    @Override
    public String toString() {
        return name + " (" + openTickets + "/" + MAX_LOAD + ")";
    }
}
public class Main {
    public static void main(String[] args) {

        Engineer eng1 = new Engineer("Rutik Jadhav");
        Engineer eng2 = new Engineer("Anil Shinde");

        for (int i = 1; i <= 6; i++) {
            boolean assigned = eng1.assign();
            System.out.println("Ticket " + i + " assigned: " + assigned);
        }
        System.out.println(eng1);
        System.out.println(eng2);
    }
}
