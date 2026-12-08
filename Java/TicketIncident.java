class Incident {
    String incidentId;
    String applicationName;

    Incident(String incidentId, String applicationName) {
        this.incidentId = incidentId;
        this.applicationName = applicationName;
    }
    void investigate(String issue) {
        System.out.println("General Incident Investigation");
    }
}
class ApplicationIncident extends Incident {

    ApplicationIncident(String incidentId, String applicationName) {
        super(incidentId, applicationName);
    }
    @Override
    void investigate(String issue) {
        if (issue.contains("NullPointerException")) {
            System.out.println("Check object initialization and application code.");
        } else if (issue.contains("timeout")) {
            System.out.println("Check application response time and dependent services.");
        } else {
            System.out.println("Review application logs.");
        }
    }
}
class DatabaseIncident extends Incident {
    DatabaseIncident(String incidentId, String applicationName) {
        super(incidentId, applicationName);
    }
    @Override
    void investigate(String issue) {
        if (issue.contains("disconnected")) {
            System.out.println("Check database connectivity and server availability.");
        } else {
            System.out.println("Check database queries and performance.");
        }
    }
}
class NetworkIncident extends Incident {

    NetworkIncident(String incidentId, String applicationName) {
        super(incidentId, applicationName);
    }
    @Override
    void investigate(String issue) {
        if (issue.contains("packet loss")) {
            System.out.println("Check network routes and packet transmission.");
        } else if (issue.contains("latency")) {
            System.out.println("Check bandwidth usage and network congestion.");
        } else {
            System.out.println("Check network devices and connectivity.");
        }
    }
}
public class TicketIncident {
    public static void main(String[] args) {
        Incident incident;
        incident = new ApplicationIncident("INC101", "Banking App");
        incident.investigate("NullPointerException");
        incident = new ApplicationIncident("INC102", "Banking App");
        incident.investigate("timeout");
        incident = new DatabaseIncident("INC103", "CRM System");
        incident.investigate("database disconnected");
        incident = new DatabaseIncident("INC104", "CRM System");
        incident.investigate("slow query");
        incident = new NetworkIncident("INC105", "Payment Gateway");
        incident.investigate("packet loss");
    }
}
